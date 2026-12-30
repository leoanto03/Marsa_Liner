package com.feedertech.finance.creditnote;

public class CreditNoteQueryUtil {

	/*
	 * ---------------------------------------------------------------------------------------
	 * VAT on a Credit Note line (Dubai - same behaviour as the General Invoice screen).
	 *
	 * A line that carries VAT is stored as TWO rows in CREDITNOTE_TEMP_DTL:
	 *   slNo n   - the line itself. vat_code / vat_perc / vat_usd (BC) / vat_aed (TC) are the
	 *              VAT of that line.
	 *   slNo n+1 - the VAT posting row. CREDITNOTE_ACCOUNT_HEAD is the VAT GL account and
	 *              CREDITNOTE_NARRATION is the account head of the line it belongs to. That
	 *              narration is what tells a generated VAT row apart from a VAT account a user
	 *              keyed in as an ordinary line.
	 * ---------------------------------------------------------------------------------------
	 */

	/** VAT GL account of the line - i.e. the account head of its VAT posting row. */
	public static final String VAT_ACCOUNT_OF_LINE = " (select vdtl.CREDITNOTE_ACCOUNT_HEAD from CREDITNOTE_TEMP_DTL vdtl "
			+ " where vdtl.CREDITNOTE_NO = cndtl.CREDITNOTE_NO and vdtl.CREDITNOTE_SLNO = cndtl.CREDITNOTE_SLNO + 1 "
			+ " and trim(coalesce(vdtl.CREDITNOTE_NARRATION,'')) = cndtl.CREDITNOTE_ACCOUNT_HEAD "
			+ " and vdtl.CREDITNOTE_ACCOUNT_HEAD in (select tax_account_id from tax) limit 1) ";

	/** Same as above but code-name, for the read only screens. */
	public static final String VAT_ACCOUNT_NAME_OF_LINE = " (select vdtl.CREDITNOTE_ACCOUNT_HEAD||'-'||coalesce(vahm.ACCT_HEAD_NAME,'') from CREDITNOTE_TEMP_DTL vdtl "
			+ " left join account_head_master vahm on vahm.ACCT_HEAD_CODE = vdtl.CREDITNOTE_ACCOUNT_HEAD "
			+ " where vdtl.CREDITNOTE_NO = cndtl.CREDITNOTE_NO and vdtl.CREDITNOTE_SLNO = cndtl.CREDITNOTE_SLNO + 1 "
			+ " and trim(coalesce(vdtl.CREDITNOTE_NARRATION,'')) = cndtl.CREDITNOTE_ACCOUNT_HEAD "
			+ " and vdtl.CREDITNOTE_ACCOUNT_HEAD in (select tax_account_id from tax) limit 1) ";

	/** "SR @ 5 %" style label of the VAT on the line. */
	public static final String VAT_TYPE_NAME_OF_LINE = " case when coalesce(trim(cndtl.vat_code),'') = '' then '' "
			+ " else trim(cndtl.vat_code)||' @ '||coalesce(cndtl.vat_perc,0)||' % ' end ";

	/** Keeps the generated VAT posting rows out of the line item lists. */
	public static final String NOT_A_VAT_LINE = " and not exists (select 1 from CREDITNOTE_TEMP_DTL pdtl "
			+ " where pdtl.CREDITNOTE_NO = cndtl.CREDITNOTE_NO and pdtl.CREDITNOTE_SLNO = cndtl.CREDITNOTE_SLNO - 1 "
			+ " and pdtl.CREDITNOTE_ACCOUNT_HEAD = trim(coalesce(cndtl.CREDITNOTE_NARRATION,'')) "
			+ " and cndtl.CREDITNOTE_ACCOUNT_HEAD in (select tax_account_id from tax)) ";

	/** Every GL account that is a VAT account, used to spot the VAT lines of a source invoice. */
	public static final String GET_TAX_ACCOUNT_IDS = "select distinct trim(tax_account_id) as tax_account_id from tax where tax_account_id is not null";

	/** Account head has a service type, i.e. it can be mapped to a VAT account. */
	public static final String VAT_SERVICE_TYPE_MAPPED = "select count(*) from account_head_master where acct_head_code = ? and service_type is not null";

	public static final String VAT_SERVICE_TYPE = "select distinct coalesce(service_type,'') from account_head_master where acct_head_code = ?";

	public static final String VAT_CLIENT_TYPE = " select coalesce(client_type,'') from country_master where country_id in (select distinct payer_country_id from payer_master where acct_head_code  = ?)";

	public static final String GET_TAX_WITHOUT_SERVCE = "select tsm.tax_type, tax_perc,tax_account_id from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where service_type = ? and   client_type = ? and now() between from_date and  to_date and tsm.tax_type not in ('SST0','SST6')";

	public static final String GET_TAX_WITHOUT_SERVCE_MALSIYA = "select tsm.tax_type, tax_perc,tax_account_id from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where service_type = ? and   client_type = ? and now() between from_date and  to_date and tsm.tax_type in ('SST0')";

	public static final String sGetAcctHeadDropDown1 = "WITH A AS(  "
			+ "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE || '-' || PAYER_NAME as text,PAYER_CURR_CODE as currencyCode from PAYER_MASTER where payer_active='Y' " 
			+ "union " 
			+ "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE || '-' || VENDOR_NAME as text,VENDOR_CURR_CODE as currencyCode from vendor_master where acct_head_code ='VGFS0002'  and vendor_active='Y' "
			+ ") " 
			+ " SELECT * FROM A ORDER BY id";
	
	public static final String sGetAcctHeadDropDown = "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE || '-' ||PAYER_SHORT_NAME || '-' || PAYER_NAME as text,PAYER_CURR_CODE as currencyCode from PAYER_MASTER ORDER BY PAYER_SHORT_NAME";

	public static final String sGetAcctHeadDropDown_Malaysia = "WITH A AS( "  
			+ "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE || '-' || PAYER_NAME as text,PAYER_CURR_CODE as currencyCode from PAYER_MASTER where payer_active='Y' " 
			+ "union " 
			+ "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE || '-' || VENDOR_NAME as text,VENDOR_CURR_CODE as currencyCode from vendor_master where acct_head_code IN('VGFS0002','VGLO0005')  and vendor_active='Y' " 
			+ ") " 
			+ " SELECT * FROM A ORDER BY id";

	public static final String sGetInvoiceNumber = " SELECT invoiceNo as id,invoiceNo as text,invoiceNo,invoiceDate,currencyCode, exgRate,invoiceAmount "
			+ " from (With t2 as (select invoiceNo,invoiceDate,currencyCode, exgRate, "
			+ " coalesce(invoiceAmount,0) invoiceAmount, coalesce(sum(cred.bc_amount),0) creditnoteAmount "
			+ " from (select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ " EXCHANGE_RATE exgRate, BC_AMOUNT invoiceAmount from GENERALINVOICE_HDR where MLO=? UNION "
			+ " select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ " EXCHANGE_RATE exgRate, TOTAL invoiceAmount from SINGLEINVOICE_HDR where AGENT=? UNION "
			+ " select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ " EXCHANGE_RATE exgRate, TOTAL invoiceAmount from PHC_INVOICE_HDR where PAYER=? UNION "
			+ " select TRANSACTION_NO as invoiceNo,TO_CHAR(TRANSACTION_DT,'DD/MM/YYYY') invoiceDate,CURRENCY as currencyCode, "
			+ " EXCHANGE_RATE as exgRate, BC_AMOUNT invoiceAmount from TRANSACTIONS_IN_OLD where NEW_PAYER_CODE=? UNION "
			+ " select DEBITNOTE_NO, TO_CHAR(DEBITNOTE_DATE,'DD/MM/YYYY'), DEBITNOTE_CURRENCY, DEBITNOTE_EXCHANGE_RATE,BC_AMOUNT "
			+ " from DEBITNOTE_HDR WHERE DEBITNOTE_ACCOUNT_HEAD=? "
			+ " union select invoice_no invoiceNo,TO_CHAR(invoice_dt,'DD/MM/YYYY') invoiceDate,currency currencyCode,"
			+ " exchange_rate exgRate,total invoiceAmount from  safeen_invoice_hdr where agent=?"
			+ " union  select invoice_no invoiceNo,TO_CHAR(invoice_dt,'DD/MM/YYYY') invoiceDate,currency currencyCode,"
			+ " exchange_rate exgRate,total invoiceAmount from safeen_phc_invoice_hdr where payer=?) T1 " + "LEFT JOIN CREDITNOTE_TEMP_HDR cred on cred.creditnote_invoice_no = t1.invoiceNo "
			+ " group by invoiceNo, invoiceDate, currencyCode,exgRate,  invoiceAmount) "
			+ " select invoiceNo,invoiceDate, currencyCode, exgRate, (invoiceAmount-creditnoteAmount) invoiceAmount from t2) t3 " + "where invoiceAmount>0";

	public static final String sGetInvoiceNumberforSingaporeUser = "SELECT invoiceNo as id,invoiceNo as text,invoiceNo,invoiceDate,currencyCode, exgRate,invoiceAmount "
			+ "from (With t2 as (select invoiceNo,invoiceDate,currencyCode, exgRate, "
			+ "coalesce(invoiceAmount,0) invoiceAmount, coalesce(sum(cred.bc_amount),0) creditnoteAmount,companyCode "
			+ "from (select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate, BC_AMOUNT invoiceAmount,gi_company_code as companyCode from GENERALINVOICE_HDR where MLO=? UNION "
			+ "select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate, TOTAL invoiceAmount,si_company_code as companyCode from SINGLEINVOICE_HDR where AGENT=? UNION "
			+ "select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate, TOTAL invoiceAmount,phc_company_code as companyCode from PHC_INVOICE_HDR where PAYER=? UNION "
			+ "select TRANSACTION_NO as invoiceNo,TO_CHAR(TRANSACTION_DT,'DD/MM/YYYY') invoiceDate,CURRENCY as currencyCode, "
			+ "EXCHANGE_RATE as exgRate, BC_AMOUNT invoiceAmount,company_code as companyCode from TRANSACTIONS_IN_OLD where NEW_PAYER_CODE=? UNION "
			+ " select DEBITNOTE_NO, TO_CHAR(DEBITNOTE_DATE,'DD/MM/YYYY'), DEBITNOTE_CURRENCY, DEBITNOTE_EXCHANGE_RATE,BC_AMOUNT,company_code as companyCode "
			+ " from DEBITNOTE_HDR WHERE DEBITNOTE_ACCOUNT_HEAD=? union"
			+ " select INVOICE_NO invoiceNo,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') invoiceDate,CURRENCY currencyCode, "
			+ "EXCHANGE_RATE exgRate, TOTAL invoiceAmount,phc_company_code as companyCode from safeen_phc_invoice_hdr where PAYER=?) T1 " + "LEFT JOIN CREDITNOTE_TEMP_HDR cred on cred.creditnote_invoice_no = t1.invoiceNo "
			+ "group by invoiceNo, invoiceDate, currencyCode,exgRate,  invoiceAmount,companyCode) "
			+ "select invoiceNo,invoiceDate, currencyCode, exgRate, (invoiceAmount-creditnoteAmount) invoiceAmount,companyCode from t2 inner join company_master cm on cm.company_code = t2.companyCode " 
			+ "where cm.active='Y' and country='SINGAPORE') t3 where invoiceAmount>0 ";

	public static final String sGetCreditNoteList = ""
			+ "SELECT   createdby,CREDITNOTE_NO,CREDITNOTE_DATE,COALESCE(PAYER_SHORT_NAME,'')||COALESCE(vendor_short_name,'') PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME, CR_AMOUNT,CR_AMOUNTUSD,created_dt,approvedate,apporved_by, "
			+ "			ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView FROM (select cn.creditnote_no, "
			+ "			case when cn.CREDITNOTE_NO like 'SICN%' and cn.approve_status ='Y' then (select TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') from creditnote_hdr  where CREDITNOTE_NO=cn.CREDITNOTE_NO) else TO_CHAR(cn.CREDITNOTE_DATE,'DD/MM/YYYY') end as CREDITNOTE_DATE , "
			+ "			  buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,buss1.vendor_short_name, "
			+ "			 CN.approve_status,c.location, c.company_name, SUM(CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code,coalesce(GET_EMPNAME(cn.CREATED_BY),'') createdby,TO_CHAR(cn.CREDITNOTE_DATE,'DD/MM/YYYY') as created_dt, (select TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') from creditnote_hdr  where CREDITNOTE_NO=cn.CREDITNOTE_NO) as approvedate,(select coalesce(GET_EMPNAME(approved_by),'') from creditnote_hdr  where CREDITNOTE_NO=cn.CREDITNOTE_NO) as apporved_by"
			+ "			 from creditnote_temp_hdr cn "
			+ "			 LEFT JOIN CREDITNOTE_TEMP_DTL CND ON  CND.creditnote_no = CN.creditnote_no "
			+ "			 LEFT JOIN payer_master buss ON buss.acct_head_code=cn.creditnote_account_head "
			+ "			 LEFT JOIN vendor_master buss1 ON buss1.acct_head_code=cn.creditnote_account_head "
			+ "			 LEFT JOIN company_master c ON c.company_code=cn.company_code "
			+ "			 GROUP BY CN.creditnote_no, CREDITNOTE_DATE,buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,approve_status,c.location,c.company_name,c.company_code,cn.CREATED_DATE,cn.CREATED_BY,buss1.vendor_short_name "
			+ "			 Order by cn.CREATED_DATE desc) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code = ? and user_id =? and to_char(CREDITNOTE_DATE::date,'YYYY') >=extract('Year' from current_date)::varchar ";


	public static final String sGetCreditNoteListSingUser = "with a as ( select invoice_no from singleinvoice_bl_dtl  where voyage in (select voyage_id from voyage where sector_id in ('CIX','CISC','GALEX','CSC','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG') union select invoice_no from generalinvoice_hdr   where voyage_code in (select voyage_id from voyage where sector_id in ('CIX','CISC','GALEX','CSC','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG') union select invoice_no from phc_invoice_bl_dtl where voyage in (select voyage_id from voyage where sector_id in ('CIX','CISC','GALEX','CSC','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG') ) SELECT   createdby,CREDITNOTE_NO,CREDITNOTE_DATE,PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME, CR_AMOUNT,CR_AMOUNTUSD,created_dt,approvedate,apporved_byur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView FROM ( select cn.creditnote_no, case when cn.CREDITNOTE_NO like 'SICN%' and cn.approve_status ='Y' then (select TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') from creditnote_hdr  where CREDITNOTE_NO=cn.CREDITNOTE_NO) else TO_CHAR(cn.CREDITNOTE_DATE,'DD/MM/YYYY') end as CREDITNOTE_DATE ,  buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO, CN.approve_status,c.location, c.company_name, SUM(CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code,coalesce(GET_EMPNAME(cn.CREATED_BY),'') createdby, (select TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') from creditnote_hdr  where CREDITNOTE_NO=cn.CREDITNOTE_NO) as approvedate,(select coalesce(GET_EMPNAME(apporved_by),'') from creditnote_hdr  where CREDITNOTE_NO=cn.CREDITNOTE_NO) as apporved_by  from creditnote_temp_hdr cn join a on CN.CREDITNOTE_INVOICE_NO=a.invoice_no LEFT JOIN CREDITNOTE_TEMP_DTL CND ON  CND.creditnote_no = CN.creditnote_no LEFT JOIN payer_master buss ON buss.acct_head_code=cn.creditnote_account_head LEFT JOIN company_master c ON c.company_code=cn.company_code GROUP BY CN.creditnote_no, CREDITNOTE_DATE,buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,approve_status,c.location,c.company_name,c.company_code,cn.CREATED_DATE,cn.CREATED_BY Order by cn.CREATED_DATE desc ) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code =? and user_id =? ";
	
	public static final String sGetCreditNoteListSingUser_search = "with a as ( select vessel,voyage,invoice_no from singleinvoice_bl_dtl  where voyage in (select voyage_id from voyage where sector_id in ('CIX','CISC','GALEX','CSC','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG') union select vessel,voyage_code as voyage,invoice_no from generalinvoice_hdr   where voyage_code in (select voyage_id from voyage where sector_id in ('CIX','CISC','GALEX','CSC','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG') union select vessel,voyage,invoice_no from phc_invoice_bl_dtl where voyage in (select voyage_id from voyage where sector_id in ('CIX','CISC','GALEX','CSC','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG') ) SELECT   createdby,CREDITNOTE_NO,CREDITNOTE_DATE,PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME, CR_AMOUNT,CR_AMOUNTUSD,ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView FROM ( select a.vessel,a.voyage,cn.creditnote_no, case when cn.CREDITNOTE_NO like 'SICN%' and cn.approve_status ='Y' then (select TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') from creditnote_hdr  where CREDITNOTE_NO=cn.CREDITNOTE_NO) else TO_CHAR(cn.CREDITNOTE_DATE,'DD/MM/YYYY') end as CREDITNOTE_DATE ,  buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO, CN.approve_status,c.location, c.company_name, SUM(CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code,coalesce(GET_EMPNAME(cn.CREATED_BY),'') createdby from creditnote_temp_hdr cn join a on CN.CREDITNOTE_INVOICE_NO=a.invoice_no LEFT JOIN CREDITNOTE_TEMP_DTL CND ON  CND.creditnote_no = CN.creditnote_no LEFT JOIN payer_master buss ON buss.acct_head_code=cn.creditnote_account_head LEFT JOIN company_master c ON c.company_code=cn.company_code GROUP BY CN.creditnote_no, CREDITNOTE_DATE,buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,approve_status,c.location,c.company_name,c.company_code,cn.CREATED_DATE,cn.CREATED_BY,a.vessel,a.voyage Order by cn.CREATED_DATE desc ) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code =? and user_id =? and ( null_or_empty(?) or trim(vessel) =?) and ( null_or_empty(?) or trim(voyage) =?)  ";

	
	public static final String sGetCreditNoteListSingUser_search_credit = "with a as ( select vessel,voyage,invoice_no from singleinvoice_bl_dtl  where voyage in (select voyage_id from voyage where sector_id in ('CIX','CISC','GALEX','CSC','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG') union select vessel,voyage_code as voyage,invoice_no from generalinvoice_hdr   where voyage_code in (select voyage_id from voyage where sector_id in ('CIX','CISC','GALEX','CSC','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG') union select vessel,voyage,invoice_no from phc_invoice_bl_dtl where voyage in (select voyage_id from voyage where sector_id in ('CIX','CISC','GALEX','CSC','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG') ) SELECT   createdby,CREDITNOTE_NO,CREDITNOTE_DATE,PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME, CR_AMOUNT,CR_AMOUNTUSD,ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView FROM ( select a.vessel,a.voyage,cn.creditnote_no, case when cn.CREDITNOTE_NO like 'SICN%' and cn.approve_status ='Y' then (select TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') from creditnote_hdr  where CREDITNOTE_NO=cn.CREDITNOTE_NO) else TO_CHAR(cn.CREDITNOTE_DATE,'DD/MM/YYYY') end as CREDITNOTE_DATE ,  buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO, CN.approve_status,c.location, c.company_name, SUM(CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code,coalesce(GET_EMPNAME(cn.CREATED_BY),'') createdby from creditnote_temp_hdr cn join a on CN.CREDITNOTE_INVOICE_NO=a.invoice_no LEFT JOIN CREDITNOTE_TEMP_DTL CND ON  CND.creditnote_no = CN.creditnote_no LEFT JOIN payer_master buss ON buss.acct_head_code=cn.creditnote_account_head LEFT JOIN company_master c ON c.company_code=cn.company_code GROUP BY CN.creditnote_no, CREDITNOTE_DATE,buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,approve_status,c.location,c.company_name,c.company_code,cn.CREATED_DATE,cn.CREATED_BY,a.vessel,a.voyage Order by cn.CREATED_DATE desc ) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code =? and user_id =?  and ( null_or_empty(?) or trim(CREDITNOTE_NO) =?) ";

	public static final String sGetCreditNoteList_search = "with a as ( select vessel,voyage,invoice_no from singleinvoice_bl_dtl  where voyage in (select voyage_id from voyage where sector_id in ('CISC','GALEX','CSC')) union select vessel,voyage_code as voyage,invoice_no from generalinvoice_hdr   where voyage_code in (select voyage_id from voyage where sector_id in ('CISC','GALEX','CSC')) union select vessel,voyage,invoice_no from phc_invoice_bl_dtl where voyage in (select voyage_id from voyage where sector_id in ('CISC','GALEX','CSC')) )"
			+ " SELECT   createdby,CREDITNOTE_NO,CREDITNOTE_DATE,COALESCE(PAYER_SHORT_NAME,'')||COALESCE(vendor_short_name,'') PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME, CR_AMOUNT,CR_AMOUNTUSD,"
			+ " ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView FROM (select a.vessel,a.voyage,cn.creditnote_no, "
			+ " case when cn.CREDITNOTE_NO like 'SICN%' and cn.approve_status ='Y' then (select TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') from creditnote_hdr  where CREDITNOTE_NO=cn.CREDITNOTE_NO) else TO_CHAR(cn.CREDITNOTE_DATE,'DD/MM/YYYY') end as CREDITNOTE_DATE ,"
			+ "  buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,buss1.vendor_short_name,"
			+ " CN.approve_status,c.location, c.company_name, SUM(CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code,coalesce(GET_EMPNAME(cn.CREATED_BY),'') createdby"
			+ " from creditnote_temp_hdr cn"
			+ " join a on CN.CREDITNOTE_INVOICE_NO=a.invoice_no "
			+ " LEFT JOIN CREDITNOTE_TEMP_DTL CND ON  CND.creditnote_no = CN.creditnote_no"
			+ " LEFT JOIN payer_master buss ON buss.acct_head_code=cn.creditnote_account_head"
			+ " LEFT JOIN vendor_master buss1 ON buss1.acct_head_code=cn.creditnote_account_head"
			+ " LEFT JOIN company_master c ON c.company_code=cn.company_code"
			+ " GROUP BY CN.creditnote_no, CREDITNOTE_DATE,buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,approve_status,c.location,c.company_name,c.company_code,cn.CREATED_DATE,cn.CREATED_BY,a.vessel,a.voyage "
			+ " Order by cn.CREATED_DATE desc) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code = ? and user_id = ? and ( null_or_empty(?) or trim(vessel) =?) and ( null_or_empty(?) or trim(voyage) =?)";
	
	
	public static final String sGetCreditNoteList_search_credit = ""
			+ "SELECT   createdby,CREDITNOTE_NO,CREDITNOTE_DATE,COALESCE(PAYER_SHORT_NAME,'')||COALESCE(vendor_short_name,'') PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME, CR_AMOUNT,CR_AMOUNTUSD, "
			+ "			ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView FROM (select cn.creditnote_no, "
			+ "			case when cn.CREDITNOTE_NO like 'SICN%' and cn.approve_status ='Y' then (select TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') from creditnote_hdr  where CREDITNOTE_NO=cn.CREDITNOTE_NO) else TO_CHAR(cn.CREDITNOTE_DATE,'DD/MM/YYYY') end as CREDITNOTE_DATE , "
			+ " "
			+ "		 "
			+ "			  buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,buss1.vendor_short_name, "
			+ "			 CN.approve_status,c.location, c.company_name, SUM(CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code,coalesce(GET_EMPNAME(cn.CREATED_BY),'') createdby "
			+ "			 from creditnote_temp_hdr cn "
			+ "			 LEFT JOIN CREDITNOTE_TEMP_DTL CND ON  CND.creditnote_no = CN.creditnote_no "
			+ "			 LEFT JOIN payer_master buss ON buss.acct_head_code=cn.creditnote_account_head "
			+ "			 LEFT JOIN vendor_master buss1 ON buss1.acct_head_code=cn.creditnote_account_head "
			+ "			 LEFT JOIN company_master c ON c.company_code=cn.company_code "
			+ "			 GROUP BY CN.creditnote_no, CREDITNOTE_DATE,buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,approve_status,c.location,c.company_name,c.company_code,cn.CREATED_DATE,cn.CREATED_BY,buss1.vendor_short_name "
			+ "			 Order by cn.CREATED_DATE desc) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code = ? and user_id = ? and CREDITNOTE_NO=?";
	
	public static final String sGetCreditNoteList_view_all = ""
			+ "SELECT   createdby,CREDITNOTE_NO,CREDITNOTE_DATE,COALESCE(PAYER_SHORT_NAME,'')||COALESCE(vendor_short_name,'') PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME, CR_AMOUNT,CR_AMOUNTUSD, "
			+ "			ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView FROM (select cn.creditnote_no, "
			+ "			case when cn.CREDITNOTE_NO like 'SICN%' and cn.approve_status ='Y' then (select TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') from creditnote_hdr  where CREDITNOTE_NO=cn.CREDITNOTE_NO) else TO_CHAR(cn.CREDITNOTE_DATE,'DD/MM/YYYY') end as CREDITNOTE_DATE , "
			+ " "
			+ "		 "
			+ "			  buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,buss1.vendor_short_name, "
			+ "			 CN.approve_status,c.location, c.company_name, SUM(CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code,coalesce(GET_EMPNAME(cn.CREATED_BY),'') createdby "
			+ "			 from creditnote_temp_hdr cn "
			+ "			 LEFT JOIN CREDITNOTE_TEMP_DTL CND ON  CND.creditnote_no = CN.creditnote_no "
			+ "			 LEFT JOIN payer_master buss ON buss.acct_head_code=cn.creditnote_account_head "
			+ "			 LEFT JOIN vendor_master buss1 ON buss1.acct_head_code=cn.creditnote_account_head "
			+ "			 LEFT JOIN company_master c ON c.company_code=cn.company_code "
			+ "			 GROUP BY CN.creditnote_no, CREDITNOTE_DATE,buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,approve_status,c.location,c.company_name,c.company_code,cn.CREATED_DATE,cn.CREATED_BY,buss1.vendor_short_name "
			+ "			 Order by cn.CREATED_DATE desc) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code";
	
	public static final String sGetCreditNotePendingList = " SELECT CREDITNOTE_NO,CREDITNOTE_DATE,COALESCE(PAYER_SHORT_NAME,'')||COALESCE(vendor_short_name,'') PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME, CR_AMOUNT,CR_AMOUNTUSD,"
			+ "ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView FROM (select cn.creditnote_no, to_char(CN.CREDITNOTE_DATE, 'dd/mm/yyyy') CREDITNOTE_DATE,  buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,"
			+ " CN.approve_status,c.location, c.company_name, SUM(CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code,buss1.vendor_short_name"
			+ " from creditnote_temp_hdr cn"
			+ " LEFT JOIN CREDITNOTE_TEMP_DTL CND ON  CND.creditnote_no = CN.creditnote_no"
			+ " LEFT JOIN payer_master buss ON buss.acct_head_code=cn.creditnote_account_head"
			+ " LEFT JOIN vendor_master buss1 ON buss1.acct_head_code=cn.creditnote_account_head"
			+ " LEFT JOIN company_master c ON c.company_code=cn.company_code"
			+ " GROUP BY CN.creditnote_no, CREDITNOTE_DATE,buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,approve_status,c.location,c.company_name,c.company_code,cn.CREATED_DATE"
			+ " Order by cn.CREATED_DATE desc) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code = ? and user_id = ? and t.company_code =? ";

	public static final String autoGenCreditNoteNo = "select ? || nvl(lpad(to_char(max(to_number(substr(CREDITNOTE_NO,7)))+1),"
			+ "decode(length(to_char(max(to_number(substr(CREDITNOTE_NO,7)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number("
			+ "substr(CREDITNOTE_NO,7)))+1)) ),'0'),'00001') as CREDITNOTE_NO from creditnote_temp_hdr where CREDITNOTE_NO like ? ORDER BY CREDITNOTE_NO DESC";

	public static final String AUTO_GEN_CREDITNOTE_NO = "SELECT CASE WHEN MAX(CREDITNOTE_NO) IS NULL THEN ? ELSE rpad(MAX(CREDITNOTE_NO),7,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(CREDITNOTE_NO),7)) as int)+1 as text),4,'0') END AS CREDITNOTE_NO " + "FROM CREDITNOTE_TEMP_HDR where CREDITNOTE_NO like ?";

	public static final String AUTO_GEN_CREDITNOTE_NO_DUBAI = "SELECT CASE WHEN MAX(CREDITNOTE_NO) IS NULL THEN ? ELSE rpad(MAX(CREDITNOTE_NO),6,?)|| "
			+ "lpad(cast(cast((SUBSTRING(MAX(CREDITNOTE_NO),6)) as int)+1 as text),4,'0') END AS CREDITNOTE_NO " + "FROM CREDITNOTE_TEMP_HDR where CREDITNOTE_NO like ?";

	public static final String autoGenCreditNoteNoDUBAI = "select ? || nvl(lpad(to_char(max(to_number(substr(CREDITNOTE_NO,6)))+1),"
			+ "decode(length(to_char(max(to_number(substr(CREDITNOTE_NO,6)))+1)),1,5,2,5,3,5,4,5,5,5, length(to_char(max(to_number("
			+ "substr(CREDITNOTE_NO,6)))+1)) ),'0'),'00001') as CREDITNOTE_NO from creditnote_temp_hdr where CREDITNOTE_NO like ? ORDER BY CREDITNOTE_NO DESC";

	public static final String saveCreditNoteData = "Insert into creditnote_temp_hdr (creditnote_no,creditnote_date,creditnote_account_head, "
			+ "creditnote_currency,creditnote_exchange_rate,creditnote_invoice_no,creditnote_narration,"
			+ "company_code,created_By,created_Date,approve_status,bc_amount,tc_amount,without_inv_no,local_amt_aed) " + " values (?,to_date(?,'dd-mm-yy'),?,?,?,?,?,?,?,now(),?,?,?,?,?)";

	public static final String sGetLocationWithInvoiceNo = "select COMPANY_CODE,LOCATION from invoices_location where INVOICE_NO=?";

	public static final String saveCreditNoteDetailData = " INSERT INTO CREDITNOTE_TEMP_DTL(CREDITNOTE_NO,CREDITNOTE_ACCOUNT_HEAD,CREDITNOTE_CURRENCY,CREDITNOTE_EXCHNAGE_RATE, "
			+ " CREDITNOTE_AMOUNT,CREDITNOTE_NARRATION,CREDITNOTE_AMOUNTUSD,CREDITNOTE_SLNO ,SUB_ACCOUNT_CODE ,EMPLOYEE,PORT,AGENT , "
			+ " LOCATION,CUSTOMER ,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER,QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE ,DEPARTMENT, "
			+ " VOYAGE,VESSEL,SECTOR,vat_code,vat_usd,vat_aed,vat_perc,local_amt_aed)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String saveCreditNoteMainHdrData = "INSERT INTO CREDITNOTE_HDR (CREDITNOTE_NO, CREDITNOTE_DATE, CREDITNOTE_ACCOUNT_HEAD, "
			+ "CREDITNOTE_CURRENCY, CREDITNOTE_EXCHANGE_RATE, CREDITNOTE_INVOICE_NO,CREDITNOTE_NARRATION, CREATED_BY, CREATED_DATE, MODIFIED_BY, "
			+ "MODIFIED_DATE, APPROVED_BY,APPROVED_DATE,COMPANY_CODE,BC_AMOUNT,TC_AMOUNT,without_inv_no,local_amt_aed)  "
			+ "SELECT CREDITNOTE_NO,  now(), CREDITNOTE_ACCOUNT_HEAD, CREDITNOTE_CURRENCY, CREDITNOTE_EXCHANGE_RATE, "
			+ "CREDITNOTE_INVOICE_NO,CREDITNOTE_NARRATION, CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE, ?, now(), COMPANY_CODE,BC_AMOUNT,TC_AMOUNT,without_inv_no,local_amt_aed "
			+ "FROM CREDITNOTE_TEMP_HDR WHERE CREDITNOTE_NO=? ";

	public static final String saveCreditNoteMainHdrDataSIN = "INSERT INTO CREDITNOTE_HDR (CREDITNOTE_NO, CREDITNOTE_DATE, CREDITNOTE_ACCOUNT_HEAD, "
			+ "CREDITNOTE_CURRENCY, CREDITNOTE_EXCHANGE_RATE, CREDITNOTE_INVOICE_NO,CREDITNOTE_NARRATION, CREATED_BY, CREATED_DATE, MODIFIED_BY, "
			+ "MODIFIED_DATE, APPROVED_BY,APPROVED_DATE,COMPANY_CODE,BC_AMOUNT,TC_AMOUNT,without_inv_no,local_amt_aed)  "
			+ "SELECT CREDITNOTE_NO, now(), CREDITNOTE_ACCOUNT_HEAD, CREDITNOTE_CURRENCY, CREDITNOTE_EXCHANGE_RATE, "
			+ "CREDITNOTE_INVOICE_NO,CREDITNOTE_NARRATION, CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE, ?, now(), COMPANY_CODE,BC_AMOUNT,TC_AMOUNT,without_inv_no,local_amt_aed "
			+ "FROM CREDITNOTE_TEMP_HDR WHERE CREDITNOTE_NO=? ";

	public static final String saveCreditNoteMainDtlData = "INSERT INTO CREDITNOTE_DTL (CREDITNOTE_NO, CREDITNOTE_ACCOUNT_HEAD, CREDITNOTE_CURRENCY, "
			+ "CREDITNOTE_EXCHNAGE_RATE, CREDITNOTE_AMOUNT, CREDITNOTE_NARRATION, CREDITNOTE_AMOUNTUSD, CREDITNOTE_SLNO,SUB_ACCOUNT_CODE,local_amt_aed) "
			+ "SELECT CREDITNOTE_NO, CREDITNOTE_ACCOUNT_HEAD, CREDITNOTE_CURRENCY, "
			+ "CREDITNOTE_EXCHNAGE_RATE, CREDITNOTE_AMOUNT, CREDITNOTE_NARRATION, CREDITNOTE_AMOUNTUSD, CREDITNOTE_SLNO,SUB_ACCOUNT_CODE,local_amt_aed "
			+ "FROM creditnote_temp_DTL WHERE CREDITNOTE_NO=?";

	public static final String updateStatusCreditNoteTempHdrData = "UPDATE CREDITNOTE_TEMP_HDR set APPROVE_STATUS=?,APPROVED_BY=?, APPROVED_DATE=now() where CREDITNOTE_NO=? ";

	// Reject only touches a still-pending ('N') credit note, so a late or repeated Reject can never overwrite an approval.
	public static final String rejectCreditNoteTempHdrData = "UPDATE CREDITNOTE_TEMP_HDR set APPROVE_STATUS='R',APPROVED_BY=?, APPROVED_DATE=now() where CREDITNOTE_NO=? and APPROVE_STATUS='N' ";

	public static final String updateStatusCreditNoteData = "Update dispute_correction set status = 'C' where transaction_no in(select invoice_no from cn_request where credit_note_no =?)";

	public static final String insertcnApp = "insert into CREDITNOTE_APPROVED(CR_NOTE_APPRV_NUMBER,CREDITNOTE_NO,"
			+ " CREDITNOTE_DT,CUSTOMER,INVOICE_NUMBERS,LOCATION,AMOUNT_USD,CREATED_BY,CREATED_DATE)values(?,?,to_date(?,'dd-mm-yyyy'),?,?,?,?,?,current_timestamp)";

	public static final String GET_CREDIT_HDR_EDIT = "select CREDITNOTE_NO creditNoteCode,TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') creditNoteDate ,CREDITNOTE_ACCOUNT_HEAD accountName ,CREDITNOTE_CURRENCY currencyCode,CREDITNOTE_EXCHANGE_RATE exgRate ,CREDITNOTE_INVOICE_NO invoiceNo, CREDITNOTE_NARRATION narration, COMPANY_CODE companyCode,COMPANY_CODE company from creditnote_temp_hdr where CREDITNOTE_NO=?";

	public static final String GET_CREDIT_DTL_EDIT = "select cndtl.CREDITNOTE_ACCOUNT_HEAD as crdtlAccountHead,CREDITNOTE_AMOUNT as tcamount,CREDITNOTE_NARRATION as narration, "
			+ " CREDITNOTE_AMOUNTUSD as bcamount,CREDITNOTE_SLNO as slNo,SUB_ACCOUNT_CODE as subAcctCode,EMPLOYEE as employeeCode, "
			+ " PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
			+ " QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,DEPARTMENT as departmentCode, "
			+ " cndtl.local_amt_aed as localAmount,trim(cndtl.vat_code) as vatCode,coalesce(cndtl.vat_perc,0) as vatPerc, "
			+ " coalesce(cndtl.vat_usd,0) as vatUsd,coalesce(cndtl.vat_aed,0) as vatAed," + VAT_ACCOUNT_OF_LINE + " as vatAccount, "
			+ " VOYAGE as voyageCode,VESSEL as vesselCode,SECTOR as sectorCode FROM CREDITNOTE_TEMP_DTL cndtl WHERE cndtl.CREDITNOTE_NO= ? "
			+ NOT_A_VAT_LINE + " order by cndtl.CREDITNOTE_SLNO ";
	
	public static final String UPDATE_CREDIT_HDR = "update creditnote_temp_hdr set creditnote_date =to_timestamp(?, 'dd/mm/yyyy'),creditnote_account_head =?,creditnote_currency =?,creditnote_exchange_rate =?,creditnote_invoice_no =?,creditnote_narration =?,company_code =?,MODIFIED_BY=?,MODIFIED_DATE=current_timestamp,BC_AMOUNT=?,TC_AMOUNT=? where creditnote_no =?";

	public static final String sDeleteCreditNoteDtl = "delete from creditnote_temp_dtl where CREDITNOTE_NO =?";

	public static final String sDeleteCreditNote = "delete from creditnote_temp_hdr where CREDITNOTE_NO =?";

	public static final String selectCreditNoteViewData = "select cnhdr.CREDITNOTE_NO creditNoteCode,"
			+ " case when approve_status ='Y' then (select TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') from creditnote_hdr  where CREDITNOTE_NO=cnhdr.CREDITNOTE_NO) else TO_CHAR(cnhdr.CREDITNOTE_DATE,'DD/MM/YYYY') end as creditNoteDate,"
			+ " cnhdr.creditnote_account_head acctHeadCode, COALESCE(payer.ACCT_HEAD_CODE||'-'||payer.Payer_name,'')||COALESCE(cnhdr.creditnote_account_head||'-'||vendor.vendor_name,'') accountName, cnhdr.CREDITNOTE_CURRENCY currencyCode,cnhdr.CREDITNOTE_EXCHANGE_RATE exgRate,cnhdr.CREDITNOTE_INVOICE_NO as  invoiceNo,"
			+ " case when cnhdr.CREDITNOTE_INVOICE_NO like '%MIN%' OR cnhdr.CREDITNOTE_INVOICE_NO like '%MOS%' then (select null_or_empty(ref_no,invoice_no) from singleinvoice_hdr where invoice_no=cnhdr.CREDITNOTE_INVOICE_NO) else  cnhdr.CREDITNOTE_INVOICE_NO end as sinseqinvoiceNo, TO_CHAR(geninv.INVOICE_DT,'DD/MM/YYYY') invoiceDate, cnhdr.CREDITNOTE_NARRATION narration, "
			+ " comp.COMPANY_CODE companyCode,comp.COMPANY_CODE||'-'||comp.COMPANY_NAME company,comp.CURRENCY as companyCurrency,comp.country as companyLocation, emp_name createdUser,rebilled_invoice rebillinvoice,coalesce(cn_amount,0) rebillamnt,TO_CHAR(cnhdr.created_date,'DD/MM/YYYY') as created_dt, (select TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') from creditnote_hdr where CREDITNOTE_NO=cnhdr.CREDITNOTE_NO) as approvedate,TO_CHAR(cnhdr.CREDITNOTE_DATE,'DD/MM/YYYY') as user_draft_selection_dt,eis.qr_code_path qrcodepath,ch.prod_uuid produuid "
			+ " from creditnote_temp_hdr cnhdr "
			+ " left join PAYER_MASTER payer on payer.ACCT_HEAD_CODE = cnhdr.CREDITNOTE_ACCOUNT_HEAD "
			+ " LEFT JOIN vendor_master vendor ON vendor.acct_head_code=cnhdr.creditnote_account_head"
			+ " left join VIEWLIST_SI_GEN_INVOICE geninv on geninv.INVOICE_NO = cnhdr.CREDITNOTE_INVOICE_NO "
			+ " left join cn_request cr on cr.credit_note_no = cnhdr.CREDITNOTE_NO "
			+ " left join company_master comp on comp.company_code = cnhdr.COMPANY_CODE  "
			+ " LEFT JOIN EMPLOYEE_MASTER emp on emp.EMP_ID = cnhdr.created_by "
			+ " left join creditnote_hdr ch on ch.creditnote_no =cnhdr.creditnote_no "
			+ " left join E_INVOICE_SUBMISSION eis on eis.invoice_no =ch.creditnote_no"
			+ " where cnhdr.CREDITNOTE_NO=? ";
	
	
	/*
	 * public static final String selectCreditNoteViewData = "" + "With t as( "
	 * +
	 * "select CREDITNOTE_NO creditNoteCode,TO_CHAR(CREDITNOTE_DATE,'DD/MM/YYYY') creditNoteDate, "
	 * +
	 * "			 cnhdr.creditnote_account_head acctHeadCode,payer.Payer_name accountName, CREDITNOTE_CURRENCY currencyCode,CREDITNOTE_EXCHANGE_RATE exgRate, "
	 * +
	 * "			 CREDITNOTE_INVOICE_NO invoiceNo, TO_CHAR(geninv.INVOICE_DT,'DD/MM/YYYY') invoiceDate, CREDITNOTE_NARRATION narration, "
	 * +
	 * "			 comp.COMPANY_CODE companyCode,comp.COMPANY_NAME company,comp.CURRENCY as companyCurrency,comp.country as companyLocation, emp_name createdUser from creditnote_temp_hdr cnhdr "
	 * +
	 * "			 left join PAYER_MASTER payer on payer.ACCT_HEAD_CODE = cnhdr.CREDITNOTE_ACCOUNT_HEAD "
	 * +
	 * "			 left join VIEWLIST_SI_GEN_INVOICE geninv on geninv.INVOICE_NO = cnhdr.CREDITNOTE_INVOICE_NO "
	 * +
	 * "			 left join company_master comp on comp.company_code = cnhdr.COMPANY_CODE "
	 * + "			 LEFT JOIN EMPLOYEE_MASTER emp on emp.EMP_ID = cnhdr.created_by " +
	 * "  where CREDITNOTE_NO=? " + ") " + " " + "select " +
	 * "t.creditNoteCode,t. creditNoteDate, " +
	 * "			t.acctHeadCode,t.accountName, t.currencyCode,t.exgRate, " +
	 * "			t.invoiceNo, t.invoiceDate, t.narration, " +
	 * "			 t.companyCode,t.company,t.companyCurrency,t.companyLocation, t.createdUser, "
	 * + "vat_code as vatcode,coalesce(vat_aed,0) as vataed, " +
	 * "coalesce(vat_usd,0) as vatusd from VW_INVOICE_QTY_DESC d,t    Where d.invoice_no = t.invoiceNo   order by sl_no,sur_id, description, sur_desc"
	 * ;
	 */
	/*
	 * public static final String selectCrediteDetailViewData =
	 * "select cndtl.CREDITNOTE_ACCOUNT_HEAD as crdtlAccountHead, ahm.ACCT_HEAD_NAME as accountHeadName,CREDITNOTE_AMOUNT as tcamount,COALESCE(CREDITNOTE_NARRATION,'') as narration, "
	 * +
	 * "CREDITNOTE_AMOUNTUSD as bcamount,CREDITNOTE_SLNO as slNo, cndtl.SUB_ACCOUNT_CODE as subAcctCode, (mlo.mlo_name || ven.vendor_name || payer.payer_name) as subAcctName, "
	 * + "EMPLOYEE as employeeCode, " +
	 * "PORT as portCode,AGENT as agentCode,LOCATION as countryCode,CUSTOMER as customerCode,SUPPLIER as supplierCode,  "
	 * +
	 * "DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, QUANTITY_FO as quantityFO, "
	 * +
	 * "PORT_SEQUENCE as portSequence,DEPARTMENT as departmentCode,VOYAGE as voyageCode,VESSEL as vesselCode,vess.VESSEL_NAME as vesselName,SECTOR as sectorCode, sect.SECTOR_NAME as sectorName "
	 * + "FROM CREDITNOTE_TEMP_DTL cndtl  " +
	 * "left join account_head_master ahm on ahm.ACCT_HEAD_CODE = cndtl.CREDITNOTE_ACCOUNT_HEAD "
	 * +
	 * "left join mlo_master mlo on mlo.acct_head_code = cndtl.SUB_ACCOUNT_CODE  "
	 * +
	 * "left join vendor_master ven on ven.acct_head_code = cndtl.SUB_ACCOUNT_CODE  "
	 * +
	 * "left join payer_master payer on payer.acct_head_code = cndtl.SUB_ACCOUNT_CODE  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = cndtl.VESSEL "
	 * + "LEFT JOIN Sector_Master sect on sect.Sector_Code = cndtl.SECTOR " +
	 * "WHERE cndtl.CREDITNOTE_NO=? ";
	 */

	public static final String selectCrediteDetailViewData = "select distinct cnh.creditnote_invoice_no as invoiceNo," + "cndtl.CREDITNOTE_ACCOUNT_HEAD as crdtlAccountHead,"
			+ " cndtl.CREDITNOTE_ACCOUNT_HEAD||'-'||ahm.ACCT_HEAD_NAME as accountHeadName,CREDITNOTE_AMOUNT as tcamount," + "COALESCE(cndtl.CREDITNOTE_NARRATION,'') as narration, "
			+ "CREDITNOTE_AMOUNTUSD as bcamount,CREDITNOTE_SLNO as slNo," + "cndtl.SUB_ACCOUNT_CODE as subAcctCode, "
			+ "cndtl.SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(ven.vendor_name,'') || COALESCE(payer.payer_name,'')  as subAcctName," + " EMPLOYEE as employeeCode, "
			+ "case when null_or_empty(PORT_SEQUENCE)=false then PORT_SEQUENCE||'-'||PORT else PORT end as portCode,AGENT as agentCode,LOCATION as countryCode," + "CUSTOMER as customerCode,SUPPLIER as supplierCode,"
			+ " DESIGNATION as designationCode,COMPANY as companyCode," + "COST_CENTER as costCenter,QUANTITY_GO as quantityGO,"
			+ " QUANTITY_FO as quantityFO, PORT_SEQUENCE as portSequence," + "DEPARTMENT as departmentCode,VOYAGE as voyageCode,"
			+ "VESSEL as vesselCode,vess.VESSEL_NAME as vesselName," + "SECTOR as sectorCode, sect.SECTOR_NAME as sectorName,cndtl.local_amt_aed as localAmount,"
			+ "trim(vat_code) as vatcode,coalesce(vat_aed,0) as vataed, " + "coalesce(vat_usd,0) as vatusd,coalesce(cndtl.vat_perc,0) as vatPerc,"
			+ VAT_ACCOUNT_OF_LINE + " as vatAccount," + VAT_ACCOUNT_NAME_OF_LINE + " as vatAccountName," + VAT_TYPE_NAME_OF_LINE + " as vatTypeName"
			+ " FROM  CREDITNOTE_TEMP_DTL cndtl"
			+ " left join account_head_master ahm on ahm.ACCT_HEAD_CODE = cndtl.CREDITNOTE_ACCOUNT_HEAD "
			+ "left join creditnote_temp_hdr cnh on cnh.creditnote_no = cndtl.creditnote_no" + " left join mlo_master mlo on mlo.acct_head_code = cndtl.SUB_ACCOUNT_CODE"
			+ " left join vendor_master ven on ven.acct_head_code = cndtl.SUB_ACCOUNT_CODE " + "left join payer_master payer on payer.acct_head_code = cndtl.SUB_ACCOUNT_CODE"
			+ " LEFT JOIN vendor_master vendor ON vendor.acct_head_code=cndtl.creditnote_account_head"
			+ " LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = cndtl.VESSEL" + " LEFT JOIN Sector_Master sect on sect.Sector_Code = cndtl.SECTOR "
			+ " WHERE cndtl.CREDITNOTE_NO=? " + NOT_A_VAT_LINE + " order by creditnote_slno";

	public static final String selectCrediteDetailViewData1 = "select distinct cnh.creditnote_invoice_no as invoiceNo," + "cndtl.CREDITNOTE_ACCOUNT_HEAD as crdtlAccountHead,"
			+ " cndtl.CREDITNOTE_ACCOUNT_HEAD||'-'||ahm.ACCT_HEAD_NAME as accountHeadName,CREDITNOTE_AMOUNT as tcamount," + "COALESCE(cndtl.CREDITNOTE_NARRATION,'') as narration, "
			+ "CREDITNOTE_AMOUNTUSD as bcamount,CREDITNOTE_SLNO as slNo," + "cndtl.SUB_ACCOUNT_CODE as subAcctCode, "
			+ "cndtl.SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(ven.vendor_name,'') || COALESCE(payer.payer_name,'')  as subAcctName," + " EMPLOYEE as employeeCode, "
			+ "PORT as portCode,AGENT as agentCode,LOCATION as countryCode," + "CUSTOMER as customerCode,SUPPLIER as supplierCode,"
			+ " DESIGNATION as designationCode,COMPANY as companyCode," + "COST_CENTER as costCenter,QUANTITY_GO as quantityGO,"
			+ " QUANTITY_FO as quantityFO, PORT_SEQUENCE as portSequence," + "DEPARTMENT as departmentCode,VOYAGE as voyageCode,"
			+ "VESSEL as vesselCode,vess.VESSEL_NAME as vesselName," + "SECTOR as sectorCode, sect.SECTOR_NAME as sectorName,"
			+ "trim(vat_code) as vatcode,coalesce(vat_aed,0) as vataed, " + "coalesce(vat_usd,0) as vatusd" + " FROM  CREDITNOTE_TEMP_DTL cndtl"
			+ " left join account_head_master ahm on ahm.ACCT_HEAD_CODE = cndtl.CREDITNOTE_ACCOUNT_HEAD "
			+ "left join creditnote_temp_hdr cnh on cnh.creditnote_no = cndtl.creditnote_no" + " left join mlo_master mlo on mlo.acct_head_code = cndtl.SUB_ACCOUNT_CODE"
			+ " left join vendor_master ven on ven.acct_head_code = cndtl.SUB_ACCOUNT_CODE " + "left join payer_master payer on payer.acct_head_code = cndtl.SUB_ACCOUNT_CODE"
			+ " LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = cndtl.VESSEL" + " LEFT JOIN Sector_Master sect on sect.Sector_Code = cndtl.SECTOR "
			+ " WHERE cndtl.CREDITNOTE_NO=? order by creditnote_slno";

	public static final String saveCreditNoteMainHdrDataSign = "INSERT INTO CREDITNOTE_HDR (CREDITNOTE_NO, CREDITNOTE_DATE, CREDITNOTE_ACCOUNT_HEAD, "
			+ "CREDITNOTE_CURRENCY, CREDITNOTE_EXCHANGE_RATE, CREDITNOTE_INVOICE_NO,CREDITNOTE_NARRATION, CREATED_BY, CREATED_DATE, MODIFIED_BY, "
			+ "MODIFIED_DATE, APPROVED_BY,APPROVED_DATE,COMPANY_CODE,BC_AMOUNT,TC_AMOUNT,without_inv_no,local_amt_aed)  "
			+ "SELECT CREDITNOTE_NO, current_timestamp, CREDITNOTE_ACCOUNT_HEAD, CREDITNOTE_CURRENCY, CREDITNOTE_EXCHANGE_RATE, "
			+ "CREDITNOTE_INVOICE_NO,CREDITNOTE_NARRATION, CREATED_BY, CREATED_DATE, MODIFIED_BY,MODIFIED_DATE, ?, current_timestamp, COMPANY_CODE,BC_AMOUNT,TC_AMOUNT,without_inv_no,local_amt_aed "
			+ "FROM CREDITNOTE_TEMP_HDR WHERE CREDITNOTE_NO=? ";

	public static final String GET_CREDIT_HDR_FOR_GI_INSERT = " select CH.CREDITNOTE_NO creditNoteCode,TO_CHAR(current_timestamp,'DD/MM/YYYY') creditNoteDate, "
			+ " CH.CREDITNOTE_ACCOUNT_HEAD accountName ,CH.CREDITNOTE_CURRENCY currencyCode,CH.CREDITNOTE_EXCHANGE_RATE exgRate , "
			+ " CH.CREDITNOTE_INVOICE_NO invoiceNo, CH.CREDITNOTE_NARRATION narration, CH.COMPANY_CODE companyCode, "
			+ " coalesce(sum(CD.CREDITNOTE_AMOUNT),0) creditAmount,coalesce(sum(CD.CREDITNOTE_AMOUNTUSD),0) creditAmountUSD,CH.local_amt_aed as totalLocalAmount "
			+ " from creditnote_hdr CH LEFT JOIN creditnote_dtl CD on CD.CREDITNOTE_NO = CH.CREDITNOTE_NO "
			+ " where CH.CREDITNOTE_NO= ? group by CH.CREDITNOTE_NO,CH.CREDITNOTE_DATE,CH.CREDITNOTE_ACCOUNT_HEAD, "
			+ " CH.CREDITNOTE_CURRENCY,CH.CREDITNOTE_EXCHANGE_RATE,CH.CREDITNOTE_INVOICE_NO,CH.CREDITNOTE_NARRATION,CH.COMPANY_CODE ";

	public static final String sSeclectCreditNoteDigitalSign = "select APPROVED_SIGN,REJECTED_REMARKS  from CREDITNOTE_HDR where CREDITNOTE_NO=?";

	// public static final String selectVoyageVesselByInvoice =
	// "select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a,
	// singleinvoice_bl_dtl b, vessel_master c where b.vessel = c.vessel_code
	// and a.invoice_no = b.invoice_no and a.invoice_no=?";

	public static final String selectVoyageVesselByInvoice = "select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a, singleinvoice_bl_dtl b, vessel_master c "
			+ "where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and a.invoice_no=? "
			+ "UNION select invoice_no,c.vessel_name as vessel_name,VOYAGE_CODE as voyage  from GENERALINVOICE_HDR b,vessel_master c "
			+ "where b.vessel = c.vessel_code and invoice_no=? " + "UNION select transaction_no, '' as vessel,Voyage from transactions_in_old where transaction_no=? "
			+ "Union select invoice_no, c.vessel_name AS vessel_name, VOYAGE AS voyage  from phc_invoice_bl_dtl b,vessel_master c "
			+ "where b.vessel = c.vessel_code and invoice_no=? "
			+ "Union select creditnote_no, '' AS vessel_name, '' AS voyage  from creditnote_temp_hdr where creditnote_no=? "
			+ "Union select creditnote_no, '' AS vessel_name, '' AS voyage  from creditnote_hdr where creditnote_no=? "
			+ "Union select invoice_no, vessel  AS vessel_name, voyage AS voyage from safeen_invoice_hdr where invoice_no=?"
			+ "Union select invoice_no, ''  AS vessel_name, '' AS voyage from safeen_phc_invoice_hdr where invoice_no=?";
	
	
	public static final String selectVoyageVesselByInvoice_SUGI = "select creditnote_no as invoice_no,vessel as vessel_name, voyage as voyage from creditnote_temp_dtl  "
+" where creditnote_no=? limit 1";

	public static String GetInvoiceAddresList = ""
			+ "select SH.INVOICE_NO as invoiceno, TO_CHAR(SH.invoice_dt,'DD-MM-YYYY') as InvoiceDate,si_company_code as slInvLocation, "
			+ "							 vbusiness_associate.company_name as payerName, vbusiness_associate.ADDRESS1, vbusiness_associate.ADDRESS2, "
			+ "							 vbusiness_associate.FAX_NO as faxno, coalesce(vbusiness_associate.tax_no,'-') as vatno,vbusiness_associate.OFFICE_TELEPHONE as officeTelephone, "
			+ "							 sh.CURRENCY,sh.EXCHANGE_RATE, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent, "
			+ "							 GET_COMPANY_NAME(GET_CUST_GEN_CODE(sh.customer))  customer,vbusiness_associate.company_code ,CM.country as locationName "
			+ "							 from SINGLEINVOICE_HDR SH Left join vbusiness_associate on vbusiness_associate.ACCT_HEAD_CODE = Sh.agent "
			+ "							 LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=si_company_code WHERE INVOICE_NO =? "
			+ "							 union select phc.INVOICE_NO as invoiceNo, TO_CHAR(phc.invoice_dt,'DD-MM-YYYY') as InvoiceDate,phc_company_code as slInvLocation, "
			+ "							 vbusiness_associate.company_name as payerName, vbusiness_associate.ADDRESS1, vbusiness_associate.ADDRESS2, "
			+ "							 vbusiness_associate.FAX_NO as faxno,coalesce(vbusiness_associate.tax_no,'-') as vatno,vbusiness_associate.OFFICE_TELEPHONE as officeTelephone, "
			+ "							 phc.currency, phc.exchange_rate, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(PAYER) as agent, "
			+ "							 GET_COMPANY_NAME(GET_CUST_GEN_CODE(phc.customer))  customer, vbusiness_associate.company_code ,CM.country as locationName   from phc_invoice_hdr phc "
			+ "							 Left join vbusiness_associate on vbusiness_associate.ACCT_HEAD_CODE = phc.payer   LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=phc_company_code "
			+ "							 where invoice_no=? union select SH.INVOICE_NO as invoiceno, TO_CHAR(SH.invoice_dt,'DD-MM-YYYY') as InvoiceDate,gi_company_code as slInvLocation, "
			+ "							 vbusiness_associate.company_name as payerName, vbusiness_associate.ADDRESS1, vbusiness_associate.ADDRESS2, "
			+ "							 vbusiness_associate.FAX_NO as faxno,coalesce(vbusiness_associate.tax_no,'-') as vatno,vbusiness_associate.OFFICE_TELEPHONE as officeTelephone, "
			+ "							 sh.CURRENCY,sh.EXCHANGE_RATE, BC_AMOUNT, TC_AMOUNT, GET_PAYER_GEN_CODE(SH.MLO) as agent, "
			+ "							 GET_COMPANY_NAME(GET_CUST_GEN_CODE(sh.customer))  customer,vbusiness_associate.company_code ,CM.country as locationName "
			+ "							 from GENERALINVOICE_HDR SH Left join vbusiness_associate on vbusiness_associate.ACCT_HEAD_CODE = Sh.MLO "
			+ "							 LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=gi_company_code WHERE INVOICE_NO =? "
			+ "							 union "
			+ "							 select sih.INVOICE_NO as invoiceNo, TO_CHAR(sih.invoice_dt,'DD-MM-YYYY') as InvoiceDate,sih.si_company_code as slInvLocation, "
			+ "							 vbusiness_associate.company_name as payerName, vbusiness_associate.ADDRESS1, vbusiness_associate.ADDRESS2, "
			+ "							 vbusiness_associate.FAX_NO as faxno,coalesce(vbusiness_associate.tax_no,'-') as vatno,vbusiness_associate.OFFICE_TELEPHONE as officeTelephone, "
			+ "							 sih.currency, sih.exchange_rate, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(sih.agent) as agent, "
			+ "							 GET_COMPANY_NAME(GET_CUST_GEN_CODE(sih.customer))  customer, vbusiness_associate.company_code ,CM.country as locationName "
			+ "							 from safeen_invoice_hdr sih "
			+ "							 Left join vbusiness_associate on vbusiness_associate.ACCT_HEAD_CODE = sih.agent   LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=sih.si_company_code "
			+ "							 where invoice_no=? "
			+ "							 union "
			+ "							  select sih.INVOICE_NO as invoiceNo, TO_CHAR(sih.invoice_dt,'DD-MM-YYYY') as InvoiceDate,sih.phc_company_code as slInvLocation, "
			+ "							 vbusiness_associate.company_name as payerName, vbusiness_associate.ADDRESS1, vbusiness_associate.ADDRESS2, "
			+ "							 vbusiness_associate.FAX_NO as faxno,coalesce(vbusiness_associate.tax_no,'-') as vatno,vbusiness_associate.OFFICE_TELEPHONE as officeTelephone, "
			+ "							 sih.currency, sih.exchange_rate, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(sih.payer) as agent, "
			+ "							 GET_COMPANY_NAME(GET_CUST_GEN_CODE(sih.customer))  customer, vbusiness_associate.company_code ,CM.country as locationName "
			+ "							 from safeen_phc_invoice_hdr sih "
			+ "							 Left join vbusiness_associate on vbusiness_associate.ACCT_HEAD_CODE = sih.payer "
			+ "							 LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=sih.phc_company_code "
			+ "							 where invoice_no=? "
			+ "			              union select thol.TRANSACTION_NO as invoiceNo,TO_CHAR(thol.TRANSACTION_DT,'DD/MM/YYYY') invoiceDate, "
			+ "							 thol.company_code as slInvLocation, COALESCE(PM.PAYER_NAME,'')||COALESCE(VM.vendor_name,'') as payerName, COALESCE(PM.PAYER_ADDRESS,'')||COALESCE(VM.vendor_address,'') as ADDRESS1, COALESCE(PM.PAYER_ADDRESS1,'')||COALESCE(vendor_address1,'') as ADDRESS2, "
			+ "							 COALESCE(PM.PAYER_FAX_NUM,'')||COALESCE(VM.vendor_fax_num,'') as faxno,COALESCE(PM.VAT_NO,'-')||COALESCE(VM.vat_no,'')  as vatno,COALESCE(PM.PAYER_OFF_TEL_NUM,'')||COALESCE(VM.vendor_telex_num,'') as officeTelephone, "
			+ "							 thol.CURRENCY, thol.EXCHANGE_RATE, 0 as TOTAL, 0 as AMTTOTAL,PM.PAYER_CODE as agent, "
			+ "							 MLO_NAME customer, PM.PAYER_CODE ,CM.COUNTRY from TRANSACTIONS_IN_OLD thol   LEFT JOIN PAYER_MASTER PM ON thol.NEW_PAYER_CODE =PM.ACCT_HEAD_CODE "
			+ "					         LEFT JOIN vendor_master VM ON VM.acct_head_code=thol.NEW_PAYER_CODE "
			+ "							 LEFT JOIN creditnote_temp_hdr cnhdr ON cnhdr.creditnote_account_head=VM.acct_head_code "
			+ "							 LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=thol.COMPANY_CODE WHERE thol.TRANSACTION_NO =? "
			+ "							  UNION select thol.DEBITNOTE_NO as invoiceNo,TO_CHAR(thol.DEBITNOTE_DATE,'DD/MM/YYYY') invoiceDate, "
			+ "							 thol.COMPANY_CODE as slInvLocation, COALESCE(PM.PAYER_NAME,'')||COALESCE(VM.vendor_name,'') as payerName, COALESCE(PM.PAYER_ADDRESS,'')||COALESCE(VM.vendor_address,'') as ADDRESS1, COALESCE(PM.PAYER_ADDRESS1,'')||COALESCE(vendor_address1,'') as ADDRESS2, "
			+ "							 COALESCE(PM.PAYER_FAX_NUM,'')||COALESCE(VM.vendor_fax_num,'') as faxno,COALESCE(PM.VAT_NO,'-')||COALESCE(VM.vat_no,'') as vatno,COALESCE(PM.PAYER_OFF_TEL_NUM,'')||COALESCE(VM.vendor_telex_num,'') as officeTelephone, "
			+ "							 thol.DEBITNOTE_CURRENCY, thol.DEBITNOTE_EXCHANGE_RATE, 0 as TOTAL, 0 as AMTTOTAL,PM.PAYER_CODE as agent, "
			+ "							 '' as customer, PM.PAYER_CODE ,CM.COUNTRY from DEBITNOTE_HDR thol   LEFT JOIN PAYER_MASTER PM ON thol.DEBITNOTE_ACCOUNT_HEAD =PM.ACCT_HEAD_CODE "
			+ "					 		 LEFT JOIN vendor_master VM ON VM.acct_head_code=thol.DEBITNOTE_ACCOUNT_HEAD "
			+ "							  LEFT JOIN creditnote_temp_hdr cnhdr ON cnhdr.creditnote_account_head=VM.acct_head_code "
			+ "							 LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=thol.COMPANY_CODE WHERE thol.DEBITNOTE_NO =? "
			+ "							   UNION  select thol.creditnote_no as invoiceNo,TO_CHAR(thol.creditnote_date,'DD/MM/YYYY') invoiceDate, thol.COMPANY_CODE as slInvLocation, COALESCE(PM.PAYER_NAME,'')||COALESCE(VM.vendor_name,'') as payerName, COALESCE(PM.PAYER_ADDRESS,'')||COALESCE(VM.vendor_address,'') as ADDRESS1, COALESCE(PM.PAYER_ADDRESS1,'')||COALESCE(vendor_address1,'') as ADDRESS2, COALESCE(PM.PAYER_FAX_NUM,'')||COALESCE(VM.vendor_fax_num,'') as faxno,COALESCE(PM.VAT_NO,'-')||COALESCE(VM.vat_no,'')  as vatno,COALESCE(PM.PAYER_OFF_TEL_NUM,'')||COALESCE(VM.vendor_telex_num,'') as officeTelephone, thol.creditnote_currency, thol.creditnote_exchange_rate, 0 as TOTAL, 0 as AMTTOTAL,PM.PAYER_CODE as agent, '' as customer, PM.PAYER_CODE ,CM.COUNTRY from creditnote_hdr thol LEFT JOIN PAYER_MASTER PM ON thol.creditnote_account_head =PM.ACCT_HEAD_CODE  LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=thol.COMPANY_CODE  LEFT JOIN vendor_master VM ON VM.acct_head_code=thol.creditnote_account_head LEFT JOIN creditnote_temp_hdr cnhdr ON cnhdr.creditnote_account_head=VM.acct_head_code WHERE thol.creditnote_no=? "
			+ "							   UNION  select thol.creditnote_no as invoiceNo,TO_CHAR(thol.creditnote_date,'DD/MM/YYYY') invoiceDate, thol.COMPANY_CODE as slInvLocation, COALESCE(PM.PAYER_NAME,'')||COALESCE(VM.vendor_name,'') as payerName, COALESCE(PM.PAYER_ADDRESS,'')||COALESCE(VM.vendor_address,'') as ADDRESS1, COALESCE(PM.PAYER_ADDRESS1,'')||COALESCE(vendor_address1,'') as ADDRESS2, COALESCE(PM.PAYER_FAX_NUM,'')||COALESCE(VM.vendor_fax_num,'') as faxno,COALESCE(PM.VAT_NO,'-')||COALESCE(VM.vat_no,'') as vatno,COALESCE(PM.PAYER_OFF_TEL_NUM,'')||COALESCE(VM.vendor_telex_num,'') as officeTelephone, thol.creditnote_currency, thol.creditnote_exchange_rate, 0 as TOTAL, 0 as AMTTOTAL,PM.PAYER_CODE as agent, '' as customer, PM.PAYER_CODE ,CM.COUNTRY from creditnote_temp_hdr thol LEFT JOIN PAYER_MASTER PM ON thol.creditnote_account_head =PM.ACCT_HEAD_CODE  LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=thol.COMPANY_CODE LEFT JOIN vendor_master VM ON VM.acct_head_code=thol.creditnote_account_head  LEFT JOIN creditnote_temp_hdr cnhdr ON cnhdr.creditnote_account_head=VM.acct_head_code WHERE thol.creditnote_no=?";
	
	public static String GetInvoiceAddresList2 = "select SH.INVOICE_NO as invoiceno, TO_CHAR(SH.invoice_dt,'DD-MM-YYYY') as InvoiceDate,(CASE WHEN si_company_code = 'C0015' THEN (CASE WHEN SH.INVOICE_NO LIKE 'DIN%' THEN 'C0001' ELSE 'C0003' END) ELSE si_company_code END) as slInvLocation, "
			+ "vbusiness_associate.company_name as payerName, vbusiness_associate.ADDRESS1, vbusiness_associate.ADDRESS2, "
			+ "vbusiness_associate.FAX_NO as faxno,coalesce(vbusiness_associate.tax_no,'-') as vatno,vbusiness_associate.OFFICE_TELEPHONE as officeTelephone, "
			+ "sh.CURRENCY,sh.EXCHANGE_RATE, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(agent) as agent, "
			+ "GET_COMPANY_NAME(GET_CUST_GEN_CODE(sh.customer))  customer,vbusiness_associate.company_code ,(CASE WHEN si_company_code = 'C0015' THEN (CASE WHEN SH.INVOICE_NO LIKE 'DIN%' THEN 'DUBAI' ELSE 'SINGAPORE' END) ELSE CM.country END) as locationName "
			+ "from SINGLEINVOICE_HDR SH Left join vbusiness_associate on vbusiness_associate.ACCT_HEAD_CODE = Sh.agent "
			+ "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=si_company_code WHERE INVOICE_NO = ? "
			+ "union select phc.INVOICE_NO as invoiceNo, TO_CHAR(phc.invoice_dt,'DD-MM-YYYY') as InvoiceDate,phc_company_code as slInvLocation, "
			+ "vbusiness_associate.company_name as payerName, vbusiness_associate.ADDRESS1, vbusiness_associate.ADDRESS2, "
			+ "vbusiness_associate.FAX_NO as faxno,coalesce(vbusiness_associate.tax_no,'-') as vatno,vbusiness_associate.OFFICE_TELEPHONE as officeTelephone, "
			+ "phc.currency, phc.exchange_rate, TOTAL, AMTTOTAL, GET_PAYER_GEN_CODE(PAYER) as agent, "
			+ "GET_COMPANY_NAME(GET_CUST_GEN_CODE(phc.customer))  customer, vbusiness_associate.company_code ,CM.country as locationName "
			+ "from phc_invoice_hdr phc "
			+ "Left join vbusiness_associate on vbusiness_associate.ACCT_HEAD_CODE = phc.payer "
			+ "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=phc_company_code "
			+ "where invoice_no=? union select SH.INVOICE_NO as invoiceno, TO_CHAR(SH.invoice_dt,'DD-MM-YYYY') as InvoiceDate,(CASE WHEN gi_company_code = 'C0015' THEN (CASE WHEN SH.INVOICE_NO LIKE 'SIGI%' THEN 'C0003' ELSE 'C0001' END) ELSE gi_company_code END) as slInvLocation, "
			+ "vbusiness_associate.company_name as payerName, vbusiness_associate.ADDRESS1, vbusiness_associate.ADDRESS2, "
			+ "vbusiness_associate.FAX_NO as faxno,coalesce(vbusiness_associate.tax_no,'-') as vatno,vbusiness_associate.OFFICE_TELEPHONE as officeTelephone, "
			+ "sh.CURRENCY,sh.EXCHANGE_RATE, BC_AMOUNT, TC_AMOUNT, GET_PAYER_GEN_CODE(SH.MLO) as agent, "
			+ "GET_COMPANY_NAME(GET_CUST_GEN_CODE(sh.customer))  customer,vbusiness_associate.company_code ,(CASE WHEN gi_company_code = 'C0015' THEN (CASE WHEN SH.INVOICE_NO LIKE 'SIGI%' THEN 'SINGAPORE' ELSE 'DUBAI' END) ELSE CM.country END) as locationName "
			+ "from GENERALINVOICE_HDR SH Left join vbusiness_associate on vbusiness_associate.ACCT_HEAD_CODE = Sh.MLO "
			+ "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=gi_company_code WHERE INVOICE_NO =? "
			+ "union select thol.TRANSACTION_NO as invoiceNo,TO_CHAR(thol.TRANSACTION_DT,'DD/MM/YYYY') invoiceDate, "
			+ "thol.company_code as slInvLocation, PM.PAYER_NAME as payerName, PM.PAYER_ADDRESS as ADDRESS1, PM.PAYER_ADDRESS1 as ADDRESS2, "
			+ "COALESCE(PM.PAYER_FAX_NUM,'') as faxno,COALESCE(PM.VAT_NO,'-')  as vatno,PM.PAYER_OFF_TEL_NUM as officeTelephone, "
			+ "thol.CURRENCY, thol.EXCHANGE_RATE, 0 as TOTAL, 0 as AMTTOTAL,PM.PAYER_CODE as agent, "
			+ "MLO_NAME customer, PM.PAYER_CODE ,CM.COUNTRY from TRANSACTIONS_IN_OLD thol "
			+ "LEFT JOIN PAYER_MASTER PM ON thol.NEW_PAYER_CODE =PM.ACCT_HEAD_CODE "
			+ "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=thol.COMPANY_CODE WHERE thol.TRANSACTION_NO = ? "
			+ " UNION select thol.DEBITNOTE_NO as invoiceNo,TO_CHAR(thol.DEBITNOTE_DATE,'DD/MM/YYYY') invoiceDate, "
			+ "(CASE WHEN thol.COMPANY_CODE = 'C0015' THEN (CASE WHEN thol.DEBITNOTE_NO LIKE 'SIDR%' THEN 'C0003' ELSE 'C0001' END) ELSE thol.COMPANY_CODE END) as slInvLocation, PM.PAYER_NAME as payerName, PM.PAYER_ADDRESS as ADDRESS1, PM.PAYER_ADDRESS1 as ADDRESS2, "
			+ "COALESCE(PM.PAYER_FAX_NUM,'') as faxno,COALESCE(PM.VAT_NO,'-')  as vatno,PM.PAYER_OFF_TEL_NUM as officeTelephone, "
			+ "thol.DEBITNOTE_CURRENCY, thol.DEBITNOTE_EXCHANGE_RATE, 0 as TOTAL, 0 as AMTTOTAL,PM.PAYER_CODE as agent, "
			+ "'' as customer, PM.PAYER_CODE ,(CASE WHEN thol.COMPANY_CODE = 'C0015' THEN (CASE WHEN thol.DEBITNOTE_NO LIKE 'SIDR%' THEN 'SINGAPORE' ELSE 'DUBAI' END) ELSE CM.COUNTRY END) from DEBITNOTE_HDR thol "
			+ "LEFT JOIN PAYER_MASTER PM ON thol.DEBITNOTE_ACCOUNT_HEAD =PM.ACCT_HEAD_CODE "
			+ "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=thol.COMPANY_CODE WHERE thol.DEBITNOTE_NO = ?"
			+ " UNION  select thol.creditnote_no as invoiceNo,TO_CHAR(thol.creditnote_date,'DD/MM/YYYY') invoiceDate, thol.COMPANY_CODE as slInvLocation, PM.PAYER_NAME as payerName, PM.PAYER_ADDRESS as ADDRESS1, PM.PAYER_ADDRESS1 as ADDRESS2, COALESCE(PM.PAYER_FAX_NUM,'') as faxno,COALESCE(PM.VAT_NO,'-')  as vatno,PM.PAYER_OFF_TEL_NUM as officeTelephone, thol.creditnote_currency, thol.creditnote_exchange_rate, 0 as TOTAL, 0 as AMTTOTAL,PM.PAYER_CODE as agent, '' as customer, PM.PAYER_CODE ,CM.COUNTRY from creditnote_hdr thol LEFT JOIN PAYER_MASTER PM ON thol.creditnote_account_head =PM.ACCT_HEAD_CODE  LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=thol.COMPANY_CODE WHERE thol.creditnote_no=? "
			+ "	UNION  select thol.creditnote_no as invoiceNo,TO_CHAR(thol.creditnote_date,'DD/MM/YYYY') invoiceDate, thol.COMPANY_CODE as slInvLocation,COALESCE(PM.PAYER_NAME,'')||COALESCE(VM.vendor_name,'') as payerName, COALESCE(PM.PAYER_ADDRESS,'')||COALESCE(VM.vendor_address,'') as ADDRESS1, COALESCE(PM.PAYER_ADDRESS1,'')||COALESCE(vendor_address1,'') as ADDRESS2, COALESCE(PM.PAYER_FAX_NUM,'')||COALESCE(VM.vendor_fax_num,'') as faxno,COALESCE(PM.VAT_NO,'-')||COALESCE(VM.vat_no,'') as vatno,COALESCE(PM.PAYER_OFF_TEL_NUM,'')||COALESCE(VM.vendor_telex_num,'') as officeTelephone, thol.creditnote_currency, thol.creditnote_exchange_rate, 0 as TOTAL, 0 as AMTTOTAL,PM.PAYER_CODE as agent, '' as customer, PM.PAYER_CODE ,CM.COUNTRY from creditnote_temp_hdr thol LEFT JOIN PAYER_MASTER PM ON thol.creditnote_account_head =PM.ACCT_HEAD_CODE LEFT JOIN vendor_master VM ON thol.creditnote_account_head =VM.ACCT_HEAD_CODE LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=thol.COMPANY_CODE WHERE thol.creditnote_no=? ";

	public static String GET_GI_DTL = "select gi_company_code company_code,sl_no as seNo,particulars as crdtlAccountHead,gd.bc_amount as bcamount,gd.tc_amount as tcamount, " 
			+ "			description as narration, vat_type  as vatCode,coalesce(vat_perc,0.00) as vatPerc, coalesce(vat_bc,0.00) as vatUsd,coalesce(vat_tc,0.00) as vatAed,gd.VESSEL as vesselCode,VOYAGE as voyageCode  from generalinvoice_dtl gd" 
			+ "			left outer join generalinvoice_hdr gh on gh.invoice_no=gd.invoice_no" 
			+ "			where gd.invoice_no=? order by sl_no";

	public static String GET_SIN_DTL = "SELECT row_number() OVER (ORDER BY sl_no) as seNo, SUR_NO as crdtlAccountHead,USD as bcAmount, LOCAL as tcAmount, trim(SUBTITLE1) as narration,vatType  as vatCode,coalesce(vatPerc,0.00)as vatPerc, coalesce(vatUsd,0.00) as vatUsd,coalesce(vatAed,0.00) as vatAed , sl_no as slNo,voyageCode,vesselCode FROM VW_INVOICE_QTY_DESC_ROW WHERE INVOICE_NO = ? order by slNo";

	public static String GET_PHC_DTL = "  select obj.sl_no as seNo,particulars as crdtlAccountHead,amount_usd as bcamount,amount as tcamount,phcbl.vessel as vesselCode,"
			+ " phcbl.voyage as voyageCode" + "  from phc_invoice_dtl obj Left join phc_invoice_bl_dtl phcbl on phcbl.invoice_no = obj.invoice_no "
			+ "  where obj.invoice_no =? order by obj.sl_no";
	 
	public static String GET_SFPHC_DTL = "" 
			+ "select sphc.sl_no as seNo,particulars as crdtlAccountHead,amount_usd as bcamount,amount as tcamount,sphcbl.vessel as vesselCode, "
			+ "			sphcbl.voyage as voyageCode "
			+ "from safeen_phc_invoice_dtl sphc left join safeen_phc_invoice_bl_dtl sphcbl on sphcbl.invoice_no=sphc.invoice_no "
			+ "where sphc.invoice_no=? order by sphc.sl_no";

	public static final String getCompanyAddres = "select LOCATION as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
			+ "fax_no as footerfaxno,email as footermail ,c.COMPANY_CODE as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId "
			+ "from singleinvoice_HDR g, company_master c  where  g.sI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO= ? UNION "
			+ "select LOCATION as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
			+ "fax_no as footerfaxno,email as footermail ,c.COMPANY_CODE as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId "
			+ "from GENERALINVOICE_HDR g, company_master c  where  g.gI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO= ? UNION "
			
+ "select LOCATION as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
+ "fax_no as footerfaxno,email as footermail ,c.COMPANY_CODE as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId "
+ "from phc_invoice_hdr phc, company_master c  where  phc.phc_company_code=c.COMPANY_CODE and INVOICE_NO= ? UNION "

			+ "select  LOCATION as locationName, company_name as officeName,vba.address as footeraddr,ph_no as footerphno, "
			+ "fax_no as footerfaxno,email as footermail ,vba.COMPANY_CODE as locationId, SUBSTR(TRANSACTION_NO, 0, 4)  as invoiceId "
			+ "from TRANSACTIONS_IN_OLD thol,company_master vba " + "WHERE  thol.company_code =  vba.company_code AND  TRANSACTION_NO = ? UNION "
			+ "select  LOCATION as locationName, company_name as officeName,vba.address as footeraddr,ph_no as footerphno, fax_no as footerfaxno,email as footermail ,vba.COMPANY_CODE as locationId, SUBSTR(creditnote_no, 0, 4)  as invoiceId "
			+ "from creditnote_hdr thol,company_master vba WHERE  thol.company_code =  vba.company_code AND  creditnote_no=?  UNION "
			+ "	select  LOCATION as locationName, company_name as officeName,vba.address as footeraddr,ph_no as footerphno, fax_no as footerfaxno,email as footermail ,vba.COMPANY_CODE as locationId, SUBSTR(creditnote_no, 0, 4) as invoiceId "
			+ " from creditnote_temp_hdr thol,company_master vba WHERE  thol.company_code =  vba.company_code AND  creditnote_no=? "
			+ " UNION "
			+ "	select  LOCATION as locationName, company_name as officeName,vba.address as footeraddr,ph_no as footerphno, fax_no as footerfaxno,email as footermail ,vba.COMPANY_CODE as locationId, SUBSTR(invoice_no, 0, 4) as invoiceId "
			+ "	from safeen_invoice_hdr sih,company_master vba WHERE  sih.si_company_code =  vba.company_code AND  invoice_no=?";

	public static final String getCompanyAddres2 = "select (CASE WHEN c.COMPANY_CODE = 'C0015' THEN (CASE WHEN INVOICE_NO LIKE 'DIN%' THEN 'DUBAI' ELSE 'SINGAPORE' END) ELSE LOCATION END) as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
			+ "fax_no as footerfaxno,email as footermail ,(CASE WHEN c.COMPANY_CODE = 'C0015' THEN (CASE WHEN INVOICE_NO LIKE 'DIN%' THEN 'C0001' ELSE 'C0003' END) ELSE c.COMPANY_CODE END) as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId "
			+ "from singleinvoice_HDR g, company_master c  where  g.sI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO= ? UNION "
			+ "select (CASE WHEN c.COMPANY_CODE = 'C0015' THEN (CASE WHEN INVOICE_NO LIKE 'SIG%' THEN 'SINGAPORE' ELSE 'DUBAI' END) ELSE LOCATION END) as locationName,company_name as officeName,c.address as footeraddr,ph_no as footerphno, "
			+ "fax_no as footerfaxno,email as footermail ,(CASE WHEN c.COMPANY_CODE = 'C0015' THEN (CASE WHEN INVOICE_NO LIKE 'SIG%' THEN 'C0003' ELSE 'C0001' END) ELSE c.COMPANY_CODE END) as locationId, SUBSTR(INVOICE_NO, 0, 4)  as invoiceId "
			+ "from GENERALINVOICE_HDR g, company_master c  where  g.gI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO= ? UNION "
			+ "select  LOCATION as locationName, company_name as officeName,vba.address as footeraddr,ph_no as footerphno, "
			+ "fax_no as footerfaxno,email as footermail ,vba.COMPANY_CODE as locationId, SUBSTR(TRANSACTION_NO, 0, 4)  as invoiceId "
			+ "from TRANSACTIONS_IN_OLD thol,company_master vba " + "WHERE  thol.company_code =  vba.company_code AND  TRANSACTION_NO = ? UNION "
			+ " select  LOCATION as locationName, company_name as officeName,vba.address as footeraddr,ph_no as footerphno, fax_no as footerfaxno,email as footermail ,vba.COMPANY_CODE as locationId, SUBSTR(creditnote_no, 0, 4)  as invoiceId "
			+ "	from creditnote_hdr thol,company_master vba WHERE  thol.company_code =  vba.company_code AND  creditnote_no=?  UNION "
			+ "	select  LOCATION as locationName, company_name as officeName,vba.address as footeraddr,ph_no as footerphno, fax_no as footerfaxno,email as footermail ,vba.COMPANY_CODE as locationId, SUBSTR(creditnote_no, 0, 4) as invoiceId "
			+ "	from creditnote_temp_hdr thol,company_master vba WHERE  thol.company_code =  vba.company_code AND  creditnote_no=? ";

	public static final String GET_PAYMENT_CENTER = "select PAYMENT_CENTER_COUNTRY from mlo_master where mlo_code =?";

	public static final String BOTH_AMOUNT = "Select  Acct_Head_Name," + "upper(CREDITNOTE_NARRATION) CREDITNOTE_NARRATION,creditnote_amount,"
			+ "creditnote_amountusd,Acct_Head_Code " + " from creditnote_temp_dtl,account_head_master " + " where creditnote_account_head=Acct_Head_Code and" + " creditnote_no=?";

	public static final String GET_PAYER_MAIL = "select PM.PAYER_FINANCE_EMAIL as payerEmail  from CREDITNOTE_HDR LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = CREDITNOTE_ACCOUNT_HEAD where CREDITNOTE_NO=?";

	public static final String check_malaysia_port = "  select * from vw_get_cn_dn_pol_check(?) ";

	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION = "select * from HEADER_GENERAL_LEDGER_NEW(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION_NEW = "select * from HEADER_GENERAL_LEDGER_NEW(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION_CN = "select * from HEADER_GENERAL_LEDGER_CN(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION_CR = "select * from HEADER_GENERAL_LEDGER_CR(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION_PCN = "select * from HEADER_GENERAL_LEDGER_CN(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION_DN = "select * from HEADER_GENERAL_LEDGER_DN(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION_RP = "select * from HEADER_GENERAL_LEDGER_NEW(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String GET_CN_APPROVED_BY_FOR_MAIL = "select approved_by from creditnote_hdr where creditnote_no=? ";

	public static final String GET_EMPLOYEE_EMAIL_CN_APPROVE = "select email_id from employee_master  where emp_id=?";

	public static final String GET_CN_CREATED_BY_FOR_MAIL = "select created_by from creditnote_hdr where creditnote_no=? ";

	public static final String GET_EXIST_CN_LIST_WITH_INVOICE = "select creditnote_no existingCreditNoteNo, bc_amount credBCAmount from CREDITNOTE_TEMP_HDR where  creditnote_invoice_no=? ";
	public static final String GET_INVOICE = "select creditnote_invoice_no from creditnote_hdr where  creditnote_no=? ";

	public static final String GET_CUSTOMER = "select coalesce(payer_name,'')||coalesce(vendor_name,'') payer_name from creditnote_hdr cn LEFT JOIN payer_master buss ON buss.acct_head_code=cn.creditnote_account_head left join vendor_master vm on vm.acct_head_code=cn.creditnote_account_head where  creditnote_no=?";

	public static String GET_CN_NOS = "select creditnote_no as creditNoteCode from creditnote_hdr where creditnote_no between ? and ?";

	public static String getCnlistEinvoice=" SELECT CASE WHEN creditnote_account_head LIKE 'P%' THEN pm.payer_name ELSE vm.vendor_name END AS MloName,creditnote_no,TO_CHAR(creditnote_date, 'DD-MM-YYYY') pur_created_date,CASE WHEN uuid IS NULL OR TRIM(uuid) = '' THEN 'N' ELSE 'Y' END AS uuidcheck,"
			+ " CASE WHEN e_inv_dt_submitted IS NOT NULL AND e_inv_dt_submitted <= NOW() - INTERVAL '72 hours' THEN 'Y' ELSE 'N' END AS is72HoursPassed,status, "
			+ " CASE WHEN prod_uuid IS NULL OR TRIM(prod_uuid) = '' THEN 'N' ELSE 'Y' END AS produuidcheck,CASE WHEN prod_e_inv_dt_submitted IS NOT null "
			+ " AND prod_e_inv_dt_submitted <= NOW() - INTERVAL '72 hours' THEN 'Y' ELSE 'N' END AS is72HoursPassedProd,prod_status prodstatus,submissionUid, uuid,"
			+ " prod_submissionUid prodsubmissionUid,prod_uuid produuid,cnh.tc_amount creditAmount FROM creditnote_hdr cnh  "
			+ " LEFT JOIN vendor_master vm on vm.acct_head_code=creditnote_account_head "
			+ " LEFT JOIN PAYER_MASTER pm on pm.ACCT_HEAD_CODE = creditnote_account_head WHERE creditnote_no like '%MACN25%' and  creditnote_date >= DATE '2025-07-01'  ORDER BY creditnote_date::date desc ";

	public static final String GET_JVNO = "SELECT creditnote_no AS cnNumber,creditnote_no as id,creditnote_no as text from creditnote_hdr ";

	public static final String REBILL_INVOICE_DETAILS = "select  null_or_empty(array_to_string(array_agg(distinct null_or_empty(rebillinvoiceNo,'')), ','),null) rebillinvoiceNo,null_or_empty(sum(rebillamt::double precision),0) rebillamt from fn_cn_invdetail (?)";

	public static final String GET_VAT_LIST = "select coalesce(vat_aed,0) as vatAed,coalesce(vat_usd,0) as vatUsd,coalesce(vat_code,'ee') as vatCode from VW_INVOICE_QTY_DESC where invoice_no = ? and sur_no = ?";

	public static final String selectCrediteDetailViewDataPrint = "SELECT * FROM (select distinct cnh.creditnote_invoice_no as invoiceNo, "
			+ "	CASE WHEN (select count(*) from CREDITNOTE_TEMP_DTL where CREDITNOTE_NO=cndtl.CREDITNOTE_NO AND CREDITNOTE_SLNO=cndtl.CREDITNOTE_SLNO-1 "
			+ " and cndtl.CREDITNOTE_ACCOUNT_HEAD in (select tax_account_id from tax))>0 THEN '' ELSE cndtl.CREDITNOTE_ACCOUNT_HEAD END as crdtlAccountHead, "
			+ "	coalesce(vat_aed,0) as vatAed, coalesce(vat_usd,0) as vatUsd, coalesce(vat_code,null) as vatCode, "
			+ "	ahm.ACCT_HEAD_NAME as accountHeadName,CREDITNOTE_AMOUNT as tcamount ,cndtl.local_amt_aed as localAmount, COALESCE(cndtl.CREDITNOTE_NARRATION,'') as narration, "
			+ "	CREDITNOTE_AMOUNTUSD as bcamount,CREDITNOTE_SLNO as slNo, cndtl.SUB_ACCOUNT_CODE as subAcctCode, "
			+ "	(mlo.mlo_name || ven.vendor_name || payer.payer_name) as subAcctName, EMPLOYEE as employeeCode, "
			+ "	PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ "	DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter,QUANTITY_GO as quantityGO, "
			+ "	QUANTITY_FO as quantityFO, PORT_SEQUENCE as portSequence, DEPARTMENT as departmentCode,VOYAGE as voyageCode, "
			+ "	VESSEL as vesselCode,vess.VESSEL_NAME as vesselName, SECTOR as sectorCode, sect.SECTOR_NAME as sectorName FROM CREDITNOTE_TEMP_DTL cndtl "
			+ "	left join account_head_master ahm on ahm.ACCT_HEAD_CODE = cndtl.CREDITNOTE_ACCOUNT_HEAD "
			+ "	left join creditnote_temp_hdr cnh on cnh.creditnote_no = cndtl.creditnote_no left join mlo_master mlo on mlo.acct_head_code = cndtl.SUB_ACCOUNT_CODE "
			+ "	left join vendor_master ven on ven.acct_head_code = cndtl.SUB_ACCOUNT_CODE left join payer_master payer on payer.acct_head_code = cndtl.SUB_ACCOUNT_CODE "
			+ "	LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = cndtl.VESSEL LEFT JOIN Sector_Master sect on sect.Sector_Code = cndtl.SECTOR "
			+ "WHERE cndtl.CREDITNOTE_NO=? " + NOT_A_VAT_LINE + " order by creditnote_slno) c WHERE crdtlAccountHead IS NOT NULL OR crdtlAccountHead::text !=''";

	// public static final String creditNoteExport
	// ="select creditnote_no as creditNoteCode,to_char(creditnote_date,'dd/mm/yyyy') as creditNoteDate,creditnote_account_head as acctHeadCode,pm.payer_name as mloName,creditnote_currency as currencyCode,creditnote_exchange_rate as exchangeRate,bc_amount as creditAmountUSD,tc_amount as creditAmount,creditnote_narration as narration from creditnote_hdr ch left join payer_master pm on pm.acct_head_code = ch.creditnote_account_head";
	public static final String creditNoteExport = "SELECT   * from(select c.company_code,creditnote_no as creditNoteCode,to_char(creditnote_date,'dd/mm/yyyy') as creditNoteDate,creditnote_account_head as acctHeadCode,pm.payer_name as mloName,creditnote_currency as currencyCode,creditnote_exchange_rate as exchangeRate,bc_amount as creditAmountUSD,tc_amount as creditAmount,creditnote_narration as narration from creditnote_hdr ch left join payer_master pm on pm.acct_head_code = ch.creditnote_account_head LEFT JOIN company_master c ON c.company_code=ch.company_code ";

	public static final String sGetCreditNotePendingList2 = " SELECT CREDITNOTE_NO,CREDITNOTE_DATE,PAYER_SHORT_NAME,CREDITNOTE_INVOICE_NO, APPROVE_STATUS,LOCATION, COMPANY_NAME, CR_AMOUNT,CR_AMOUNTUSD,"
			+ "ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView FROM (select cn.creditnote_no, to_char(CN.CREDITNOTE_DATE, 'dd/mm/yyyy') CREDITNOTE_DATE,  buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,"
			+ " CN.approve_status,c.location, c.company_name, SUM(CREDITNOTE_AMOUNT) CR_AMOUNT,SUM(CREDITNOTE_AMOUNTUSD) CR_AMOUNTUSD ,c.company_code"
			+ " from creditnote_temp_hdr cn"
			+ " LEFT JOIN CREDITNOTE_TEMP_DTL CND ON  CND.creditnote_no = CN.creditnote_no"
			+ " LEFT JOIN payer_master buss ON buss.acct_head_code=cn.creditnote_account_head"
			+ " LEFT JOIN company_master c ON c.company_code=cn.company_code"
			+ " GROUP BY CN.creditnote_no, CREDITNOTE_DATE,buss.PAYER_SHORT_NAME, CN.CREDITNOTE_INVOICE_NO,approve_status,c.location,c.company_name,c.company_code,cn.CREATED_DATE"
			+ " Order by cn.CREATED_DATE desc) t inner join  VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = t.company_code where form_code = ? and user_id = ? and t.company_code =? and APPROVE_STATUS = 'N'";

//	public static final String GET_ACTUAL_INV_DTL = "select substr(sur_desc,4,length(sur_desc)-7)"
//			+ " ||':'||subtitle1 as narration,coalesce(usd::numeric,0.00) as bcamount from "
//			+ "VW_INVOICE_QTY_DESC where invoice_no = ? union select 'Total' as narration,"
//			+ "coalesce(sum(usd :: numeric),0.00)  as bcamount from VW_INVOICE_QTY_DESC "
//			+ "where invoice_no = ? order by narration,bcamount asc";
	
	public static final String GET_ACTUAL_INV_DTL = "select substr(sur_desc,4,length(sur_desc)-7) ||':'||subtitle1 as narration,case when get_loading_spl_invno(invoice_no)='BREAKBULK' then lmpsrate "
			+ " else  coalesce(usd::numeric,0.00) end as bcamount from VW_INVOICE_QTY_DESC where invoice_no = ? "
			+ " union "
			+ " select 'Total' as narration,coalesce(sum(case when get_loading_spl_invno(invoice_no)='BREAKBULK' then "
			+ " lmpsrate else  coalesce(usd::numeric,0.00) end),0.00)  as bcamount from VW_INVOICE_QTY_DESC "
			+ " where invoice_no = ? order by narration,bcamount asc";

//	public static final String GET_REBILL_INV_DTL = 	
//		"(select narration,bcamount from vw_cn_req(?,?,?,?)order by narration,bcamount asc) union all  (select 'Total':: character varying as narration, coalesce(sum(bcamount::numeric),0.00) as bcamount from vw_cn_req(?,?,?,?) order by narration,bcamount asc)  ";
	
	public static final String GET_REBILL_INV_DTL = 	
			"(select narration,bcamount from vw_cn_req_test(?,?,?,?)order by narration,bcamount asc) union all  (select 'Total':: character varying as narration, coalesce(sum(bcamount::numeric),0.00) as bcamount from vw_cn_req_test(?,?,?,?) order by narration,bcamount asc)  ";
	
	public static final String GET_REBILL_INV_DTL_for_rebil = "( select * from vw_cn_req_for_rebill(?,?,?,?) order by narration,bcamount asc ) "
			+ " union all select '' as accountHead,'Total' as narration,'' as vesselCode,'' as voyageCode ,'' as sectorCode ,'' as vatAccount  ,'' as vatType, coalesce(sum(bcamount::numeric),0.00),coalesce(sum(tcamount::numeric),0.00) from vw_cn_req_for_rebill(?,?,?,?) order by narration,bcamount asc";
	
	public static final String GET_REBILL_INV_dn_DTL = "select * from vw_dn_req(?,?,?,?) union select 'Total' as narration,coalesce(sum(bcamount::numeric),0.00) as bcamount from vw_dn_req(?,?,?,?) order by narration,bcamount asc";

	public static final String quot_payer = "select shipper_id from quotation_port_pair  where quotation_no  = ? ";

	public static final String bl_no = "select  bl_no from singleinvoice_bl_dtl where invoice_no  = ?";

	public static final String GET_DIFF_INV_dn_DTL = "select * from vw_dn_req_difference(?,?,?,?) "; 
	
	public static final String GET_DIFF_INV_DTL = "select * from vw_cn_req_difference_test(?,?,?,?) "; 
	
	public static final String GET_ACTUAL_INV_DTL_GI = "select description as narration,coalesce(bc_amount::numeric,0.00) as bcamount from generalinvoice_dtl where invoice_no = ? union select 'Total' as narration,coalesce(sum(bc_amount :: numeric),0.00)  as bcamount from generalinvoice_dtl where invoice_no = ? order by narration,bcamount asc";

	public static final String GET_SFI_DTL = " select row_number() OVER (ORDER BY sid.sl_no) as seNo,sid.particulars as crdtlAccountHead,sid.amount_usd as bcAmount,sid.amount as tcAmount,sid.description as narration,sih.vessel as vesselCode,sih.voyage as voyageCode"
			+ " from  safeen_invoice_dtl  sid left join safeen_invoice_hdr sih on sih.invoice_no=sid.invoice_no where sid.invoice_no=?";
	
	public static String getCNHeaders =" SELECT creditnote_no invoiceno, to_char(creditnote_date,'YYYY-MM-DD') invoicedate, CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.payer_name ELSE vm.vendor_name END AS payer, "
			+ " LEFT(CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.payer_address ELSE vm.vendor_address END, 50) AS payeraddress,"
			+ " COALESCE((SUBSTRING(CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.payer_address ELSE vm.vendor_address END FROM 51 FOR 50)), '') AS payeraddress1, "
			+ " COALESCE((SUBSTRING(CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.payer_address ELSE vm.vendor_address END FROM 101)), '') AS payeraddress2,"
			+ " CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN REPLACE(pm.payer_off_tel_num, ' ', '') ELSE REPLACE(vm.vendor_off_tel_num, ' ', '') END AS payerphno,"
			+ " CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.payer_email ELSE vm.vendor_email END AS payeremail, "
			+ " CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.tin ELSE vm.tin END AS payertin, "
			+ " 'NA' AS payersst,CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.city_name ELSE vm.city_name END AS cityname,"
			+ " CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.post_code ELSE vm.post_code END AS postcode,"
			+ " CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.country_code ELSE vm.country_code END AS countrycode, "
			+ " CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.state_code ELSE vm.state_code END AS statecode,"
			+ " CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.idtype ELSE vm.idtype END AS idtype, "
			+ " CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.idtypedesc ELSE vm.idtypedesc END AS idtypedesc,"
			+ " CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.idtype ELSE vm.idtype END AS payerbrn, "
			+ " CASE WHEN pcn.creditnote_account_head  LIKE 'P%' THEN pm.sst_number ELSE vm.sst_number END AS sstnumber "
			+ " FROM creditnote_hdr pcn "
			+ " LEFT JOIN payer_master pm ON pm.acct_head_code = pcn.creditnote_account_head "
			+ " LEFT JOIN vendor_master vm ON vm.acct_head_code = pcn.creditnote_account_head "
			+ " WHERE creditnote_no =? ";

	public static String getCNDetails ="SELECT cd.creditnote_no AS invoiceno, ROUND(SUM(CASE WHEN cd.creditnote_account_head NOT LIKE '2002%' THEN cd.creditnote_amount ELSE 0 END), 2) AS taxableamount, ROUND(SUM(CASE WHEN cd.creditnote_account_head LIKE '2002%' THEN cd.creditnote_amount ELSE 0 END), 2) AS taxamount, ROUND(SUM(cd.creditnote_amount), 2) AS totalPayableAmount, STRING_AGG(CASE WHEN cd.creditnote_account_head NOT LIKE '2002%' THEN cd.creditnote_narration ELSE NULL END, '') AS description FROM creditnote_dtl cd FULL OUTER JOIN creditnote_hdr ch USING (creditnote_no) LEFT JOIN account_head_master ahm ON ahm.acct_head_code = cd.creditnote_narration WHERE cd.creditnote_no = ? GROUP BY cd.creditnote_no";
	
	public static String insertLog ="insert into invoice_myr_submission_log_detail(invoice_no,payloadjson,finaljson,status,resp_description,service,created_dt) values(?,?,?,?,?,?,now())";

	public static String insertLog1 ="insert into invoice_myr_submission_log_detail(invoice_no,submissionUid,uuid,payloadjson,finaljson,status,resp_description,service,created_dt) values(?,?,?,?,?,?,?,?,now())";

	public static String updateGLInvoice ="update creditnote_hdr set submissionuid=?,uuid =?,e_inv_dt_submitted=now() where creditnote_no =?";
	
	public static String updateGLInvoiceProd ="update creditnote_hdr set prod_submissionUid=?,prod_uuid =?,prod_e_inv_dt_submitted=now() where creditnote_no =?";

	public static String insertException ="insert into invoice_myr_submission_log_detail(invoice_no,service,created_dt) values(?,?,now())";

	public static String insertErrorLog ="insert into invoice_myr_submission_log_detail(uuid,status,resp_description,error_code,description,service,created_dt) values(?,?,?,?,?,?,now())";

	public static String insertCancelLog ="insert into invoice_myr_submission_log_detail(uuid,status,resp_description,error_code,service,created_dt) values(?,?,?,?,?,now())";

	public static String updateGeneralInvoiceCancel ="update creditnote_hdr set status=?,e_inv_dt_submitted=now() where uuid=?";
	
	public static String updateGeneralInvoiceInsert ="update creditnote_hdr set status=?,e_inv_dt_submitted=now() where creditnote_no=?";
	
    public static String updateGeneralInvoiceCancelProd ="update creditnote_hdr set prod_status=?,prod_e_inv_dt_submitted=now() where prod_uuid=?";
	
	public static String updateGeneralInvoiceInsertProd ="update creditnote_hdr set prod_status=?,prod_e_inv_dt_submitted=now() where creditnote_no=?";

	public static String insertExceptionTIN ="insert into invoice_myr_submission_log_detail(invoice_no,resp_description,status,service,created_dt) values(?,?,?,?,now())";

	public static String insertExceptionDetails ="insert into invoice_myr_submission_log_detail(invoice_no,service,resp_description,created_dt) values(?,?,?,now())";

}
