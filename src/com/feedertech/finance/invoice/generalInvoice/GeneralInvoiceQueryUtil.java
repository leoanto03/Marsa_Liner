package com.feedertech.finance.invoice.generalInvoice;

public class GeneralInvoiceQueryUtil {

	public static String GETVESSELLIST = "select VESSEL_CODE || '-' ||VESSEL_NAME as text,VESSEL_CODE as id from vessel_master ";

	public static String GETVOYAGELIST = "select VOYAGE_ID as text , VOYAGE_ID as id ,SECTOR_ID as ServiceName from voyage where vessel_id= ?";

	public static String EDITGENERALINVOICE = " select invoice_no as InvoiceNo , TO_CHAR(a.Invoice_dt,'DD-MM-YYYY') as InvoiceDate,a.CUSTOMER as CustomerName, a.MLO as MloName, "
			+ " b.CURRENCY_CODE as CurrencyName, a.exchange_rate as ExchangeRate, a.tues_20 as Unit20, a.tues_40 as Unit40, a.voyage_code as Voyage, "
			+ " a.vessel as VesselName,a.sector as ServiceName, a.BC_AMOUNT as TotalBCamount, a.TC_AMOUNT as TotalTCamount, a.pol as Pol, "
			+ " a.pod as Pod, a.subject as Subject, a.GI_COMPANY_CODE as CompanyCode,BLRELATED as BlRelated from generalinvoice_hdr a, currency_master b "
			+ " where a.currency = b.CURRENCY_CODE and invoice_no = ?";

	public static String ADDBL = "INSERT INTO GENERAL_INVOICE_BL values (?,?)";

	public static String ADDBLDF = "INSERT INTO GENERAL_INVOICE_BL_DF values (?,?,?,?)";

	public static String ADD_BL_DRAFT = "INSERT INTO GENERAL_INVOICE_BL_DRAFT values (?,?)";

	public static String ADD_BL_DRAFT_DF = "INSERT INTO general_invoice_bl_df_draft values (?,?,?)";

	public static String INSERT_GL = "select * from header_general_ledger_GI(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String GETEXCHANGERATE = "select currency as CustomerCode,currency_name as CustomerName,CURRENCY_CONVER_FROM as ExchangeRateFrom , CURRENCY_CONVER_TO as ExchangeRateTo ,CURRENCY_FRACTION fraction,value as currencyValue from currency_master c,exchange_rate_table e, mlo_master m where m.MLO_CURR_CODE=c.CURRENCY_CODE and c.CURRENCY_CODE=e.CURRENCY  and e.EX_DATE=to_date(?,'dd/mm/yyyy') and mlo_CODE=?";

	public static String getvattype="select vat_type ||' @ '||vat_perc||' % ' as vattype  from  generalinvoice_dtl where invoice_no =? and sl_no =1;";
	/*
	 * public static String GETBLLIST =
	 * "SELECT v.BL_NO as id,v.BL_NO as text, v.COMPANY_NAME as CustomerName , v.POL as Pol, v.POD as Pod, v.VOYAGE as Voyage, v.VESSEL as VesselName, v.SECTOR as ServiceName,v.MLO as MloCode,to_char(L.SAILING_DT,'dd/mm/yyyy') as sailingDate from VLIST_OF_BL_NOT_LINKED v JOIN bill_of_lading_hdr b  on b.bl_no=v.BL_NO  join LOADING_SUMMARY l on  b.loading_no=l.loading_id   where    V.VOYAGE = ?  and v.POL=? order by v.voyage,v.COMPANY_NAME,v.BL_NO"
	 * ;
	 */

	public static String GETBLLIST = "SELECT    BILL_OF_LADING_HDR.BL_NO as id,BILL_OF_LADING_HDR.BL_NO as text, BILL_OF_LADING_HDR.POL, "
			+ "BILL_OF_LADING_HDR.POD, BILL_OF_LADING_HDR.MLO,MLO_MASTER.MLO_NAME, BILL_OF_LADING_HDR.VOYAGE, "
			+ "VOYAGE.VESSEL_ID AS VESSEL,SECTOR_MASTER.SECTOR_NAME AS SECTOR, VOYAGE.SECTOR_ID,(select count(*) from general_invoice_bl where general_invoice_bl.bl_no =BILL_OF_LADING_HDR.BL_NO) count "
			+ "FROM   BILL_OF_LADING_HDR INNER JOIN " + "MLO_MASTER ON BILL_OF_LADING_HDR.MLO = MLO_MASTER.MLO_CODE INNER JOIN "
			+ "VOYAGE ON BILL_OF_LADING_HDR.VOYAGE = VOYAGE.VOYAGE_ID INNER JOIN " + "SECTOR_MASTER ON VOYAGE.SECTOR_ID = SECTOR_MASTER.SECTOR_CODE "
			+ "where   BILL_OF_LADING_HDR.VOYAGE = ?  and BILL_OF_LADING_HDR.POL =? AND BILL_OF_LADING_HDR.MLO=?";

	public static String GETGENERALINVOICELIST = "select * from (SELECT k.INVOICE_NO as InvoiceNo,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate,"
			+ " GET_COMPANY_NAME(CUSTOMER) as CustomerName,k.subject as Subject,  k.inv_quotation as QuotationNumber, PM.PAYER_NAME as MloName,is_verified verified,"
			+ " k.BLRELATED as BlRelated,k.DFRELATED as dfRelated,k.vessel as VesselCode,k.voyage_code as voyage,k.GI_COMPANY_CODE as CompanyCode,coalesce(bl.bl_no,'') ||coalesce(replace(bl1.bl_no,',',' '),'') as bl,  coalesce(replace(bl1.loadingNo,',',' '),'') as loadingNo, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView, true as chkvoyage FROM GENERALINVOICE_HDR k"
			+ " LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE LEFT JOIN general_invoice_bl bl on bl.invoice_no = k.invoice_no  LEFT JOIN general_invoice_bl_df bl1 on bll.invoice_no = k.invoice_no   where form_code = ? and user_id = ? order by CREATED_DT desc) TEMP";

	public static String GETGENERALINVOICELISTNEW = "select * from (SELECT k.INVOICE_NO as InvoiceNo,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate, (select e.emp_name from employee_master e where e.emp_id = k.created_by) as createdBy,"
			+ " (case when k.invoice_no in (select invoice_no from GENERALINVOICE_HDR   order by created_dt desc limit 1) then 'Y' Else 'N' End) as isLast, "
			+ " GET_COMPANY_NAME(CUSTOMER) as CustomerName,k.subject as Subject,  k.inv_quotation as QuotationNumber, PM.PAYER_NAME as MloName,is_verified verified,"
			+ " k.BLRELATED as BlRelated, k.DFRELATED as dfRelated,k.vessel as VesselCode,k.voyage_code as voyage,k.GI_COMPANY_CODE as CompanyCode,coalesce(bl.bl_no,'') ||coalesce(replace(bl1.bl_no,',',' '),'') || coalesce(replace(bl1.loadingNo,',',' '),'')  as bl,  coalesce(replace(bl1.loadingNo,',',' '),'') as loadingNo, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView, true as chkvoyage,"
			+ " k.currency as CurrencyCode, k.exchange_rate as ExchangeRate, k.tc_amount as TotalTCamount, k.bc_amount as TotalBCamount  FROM GENERALINVOICE_HDR k"
			+ " LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE LEFT JOIN general_invoice_bl bl on bl.invoice_no = k.invoice_no  LEFT JOIN general_invoice_bl_df bl1 on bl1.invoice_no = k.invoice_no  where form_code = ? and user_id = ? and CREATED_DT::date between now()::date - 10 and now()::date order by CREATED_DT desc) TEMP";
	
	public static String GETGENERALINVOICELISTALL_NEW = "select * from (SELECT k.INVOICE_NO as InvoiceNo,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate, (select e.emp_name from employee_master e where e.emp_id = k.created_by) as createdBy,"
			+ " (case when k.invoice_no in (select invoice_no from GENERALINVOICE_HDR   order by created_dt desc limit 1) then 'Y' Else 'N' End) as isLast, "
			+ " GET_COMPANY_NAME(CUSTOMER) as CustomerName,k.subject as Subject,  k.inv_quotation as QuotationNumber, PM.PAYER_NAME as MloName,is_verified verified,"
			+ " k.BLRELATED as BlRelated, k.DFRELATED as dfRelated,k.vessel as VesselCode,k.voyage_code as voyage,k.GI_COMPANY_CODE as CompanyCode,coalesce(bl.bl_no,'') ||coalesce(replace(bl1.bl_no,',',' '),'') || coalesce(replace(bl1.loadingNo,',',' '),'')  as bl,  coalesce(replace(bl1.loadingNo,',',' '),'') as loadingNo, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView, true as chkvoyage,"
			+ " k.currency as CurrencyCode, k.exchange_rate as ExchangeRate, k.tc_amount as TotalTCamount, k.bc_amount as TotalBCamount  FROM GENERALINVOICE_HDR k"
			+ " LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE LEFT JOIN general_invoice_bl bl on bl.invoice_no = k.invoice_no  LEFT JOIN general_invoice_bl_df bl1 on bl1.invoice_no = k.invoice_no  where form_code = ? and user_id = ? order by CREATED_DT desc) TEMP";

	public static String GETGENERALINVOICELISTNEW_SING_USER = "select * from (with a as (select invoice_no from generalinvoice_hdr   where voyage_code in (select voyage_id from voyage where sector_id in ('CISC','GALEX','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG') or gi_company_code='C0032') SELECT k.INVOICE_NO as InvoiceNo,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate, (select e.emp_name from employee_master e where e.emp_id = k.created_by) as createdBy, (case when k.invoice_no in (select invoice_no from GENERALINVOICE_HDR   order by created_dt desc limit 1) then 'Y' Else 'N' End) as isLast, GET_COMPANY_NAME(CUSTOMER) as CustomerName,k.subject as Subject,  k.inv_quotation as QuotationNumber, PM.PAYER_NAME as MloName,is_verified verified, k.BLRELATED as BlRelated,k.DFRELATED as dfRelated,k.vessel as VesselCode,k.voyage_code as voyage,k.GI_COMPANY_CODE as CompanyCode,coalesce(bl.bl_no,'') || coalesce(replace(bl1.bl_no,',',' '),'') || coalesce(replace(bl1.loadingNo,',',' '),'')  as bl,  coalesce(replace(bl1.loadingNo,',',' '),'') as loadingNo, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView, true as chkvoyage, k.currency as CurrencyCode, k.exchange_rate as ExchangeRate, k.tc_amount as TotalTCamount, k.bc_amount as TotalBCamount  FROM GENERALINVOICE_HDR k join a on k.INVOICE_NO=a.invoice_no LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE LEFT JOIN general_invoice_bl bl on bl.invoice_no = k.invoice_no  LEFT JOIN general_invoice_bl_df bl1 on bl1.invoice_no = k.invoice_no   where form_code =? and user_id =? and CREATED_DT::date between now()::date - 10 and now()::date order by CREATED_DT desc ) TEMP";

	public static String GETGENERALINVOICELISTALL_NEW_SING_USER = "select * from (with a as (select invoice_no from generalinvoice_hdr   where voyage_code in (select voyage_id from voyage where sector_id in ('CISC','GALEX','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG') or gi_company_code='C0032') SELECT k.INVOICE_NO as InvoiceNo,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate, (select e.emp_name from employee_master e where e.emp_id = k.created_by) as createdBy, (case when k.invoice_no in (select invoice_no from GENERALINVOICE_HDR   order by created_dt desc limit 1) then 'Y' Else 'N' End) as isLast, GET_COMPANY_NAME(CUSTOMER) as CustomerName,k.subject as Subject,  k.inv_quotation as QuotationNumber, PM.PAYER_NAME as MloName,is_verified verified, k.BLRELATED as BlRelated,k.DFRELATED as dfRelated,k.vessel as VesselCode,k.voyage_code as voyage,k.GI_COMPANY_CODE as CompanyCode,coalesce(bl.bl_no,'') || coalesce(replace(bl1.bl_no,',',' '),'') || coalesce(replace(bl1.loadingNo,',',' '),'')  as bl,  coalesce(replace(bl1.loadingNo,',',' '),'') as loadingNo, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView, true as chkvoyage, k.currency as CurrencyCode, k.exchange_rate as ExchangeRate, k.tc_amount as TotalTCamount, k.bc_amount as TotalBCamount  FROM GENERALINVOICE_HDR k join a on k.INVOICE_NO=a.invoice_no LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE LEFT JOIN general_invoice_bl bl on bl.invoice_no = k.invoice_no  LEFT JOIN general_invoice_bl_df bl1 on bl1.invoice_no = k.invoice_no   where form_code =? and user_id =? order by CREATED_DT desc ) TEMP";

	public static String GETCUSTOMERLIST = "select MLO_CODE as id,acct_head_code ||'-'|| mlo_name as text,COALESCE(MLO_CURR_CODE,'USD') as CurrencyCode,COALESCE(MLO_EXG_RATE,1.0) as ExchangeRate from mlo_master order by text";

	public static String GETQUOTATIONLIST = "(select qo.quotation_no as id, qo.quotation_no as text from quotation_port_pair Q1 join quotation qo on Q1.quotation_no = qo.quotation_no and qo.active='Y' and q1.active ='Y' and qo.quotation_dt is not null and qo.quotation_dt::date>(now()-interval'1 year')::date order by qo.quotation_dt desc ) "
			+ " union  select 'NIL' as id,'NIL' as text  order by id";

	public static String GETCUSTOMERLISTBYVOYAGE = "select MLO_CODE as id,mlo_short_name ||'-'|| mlo_name as text,COALESCE(MLO_CURR_CODE,'USD') as CurrencyCode,COALESCE(MLO_EXG_RATE,1.0) as ExchangeRate "
			+ "from mlo_master  where MLO_CODE IN (select distinct(mlo) from loading_summary where voyage_id=?  union all select mlo_code from mlo_master where mlo_code='C01022') order by text";

	public static String GETMLOLIST = "SELECT  ACCT_HEAD_CODE as id,ACCT_HEAD_CODE||'-'||PAYER_NAME as text,PAYER_CURR_CODE as currencyCode,"
			+ " PAYER_EXG_RATE as ExchangeRate,Payer_address as payerAddress,port_code as pol,pod,payer_short_name as payerShortName    FROM "
			+ "	(SELECT PA.ACCT_HEAD_CODE , PA.PAYER_NAME,PA.PAYER_CURR_CODE,PA.PAYER_EXG_RATE,Payer_address,s.port_code,s.pod,payer_short_name" + " FROM PAYER_MASTER PA "
			+ "	JOIN MLO_MASTER_DTL S ON S.PAYER_ID = PA.PAYER_CODE  AND S.MLO_CODE= ? and payer_active = 'Y') TEMP";

	public static String GETMLOLISTBYPOL = "SELECT  ACCT_HEAD_CODE as id,ACCT_HEAD_CODE||'-'||PAYER_NAME as text,PAYER_CURR_CODE as currencyCode,"
			+ " PAYER_EXG_RATE as ExchangeRate,Payer_address as payerAddress,port_code as pol,pod,payer_short_name as payerShortName   FROM "
			+ "	(SELECT PA.ACCT_HEAD_CODE , PA.PAYER_NAME,PA.PAYER_CURR_CODE,PA.PAYER_EXG_RATE,Payer_address,s.port_code,s.pod,payer_short_name  " + " FROM PAYER_MASTER PA "
			+ "	JOIN MLO_MASTER_DTL S ON S.PAYER_ID = PA.PAYER_CODE  AND S.MLO_CODE= ? and payer_active = 'Y') TEMP WHERE port_code=? ";

	public static String GETVESSELVOYAGELIST = " SELECT distinct VOYAGE_ID as text,VOYAGE_ID as id,VESSEL_ID as VesselCode,vessel_name as VesselName, "
			+ " SECTOR_NAME as ServiceName,  SECTOR_ID as ServiceCode from voyage_pol_pod_seq, vessel_master " + " where vessel_code = VESSEL_ID ";

	public static String GETPORTLIST = "select distinct from_port_id as text, from_port_id as id" + " from voyage_port,port_master where"
			+ " from_port_id = port_code and voyage_id = ?";

	public static String GETACCOUNTHEADLIST = "select acct_head_code ||  ' - ' || acct_head_name as text, acct_head_code as id"
			+ " from account_head_master where acct_head_status = 'Y'  order by acct_head_code ASC";
	public static String GETACCOUNTHEADLIST_OTHERS = "select acct_head_code ||  ' - ' || acct_head_name as text, acct_head_code as id"
			+ " from account_head_master where acct_head_status = 'Y' and  acct_head_for='A'";
	public static String GET_GENERAL_INV_LOCATION = "select country as location from company_master where company_code = ?";

	public static String GET_GENERAL_INVOICE_NO = "SELECT CASE WHEN MAX(invoice_no) IS NULL THEN ? ELSE rpad(MAX(invoice_no),?,?)|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(invoice_no),?)) as int)+1 as text),4,'0') END AS invoice_no " + " FROM generalinvoice_hdr where invoice_no like ?";

	public static String GET_GENERAL_INVOICE_NO_DRAFT = "SELECT CASE WHEN MAX(invoice_no) IS NULL THEN ? ELSE rpad(MAX(invoice_no),?,?)|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(invoice_no),?)) as int)+1 as text),4,'0') END AS invoice_no " + " FROM generalinvoice_hdr_draft where invoice_no like ?";

	public static String GET_MISC_INVOICE_NO = "SELECT CASE WHEN MAX(invoice_no) IS NULL THEN ? ELSE rpad(MAX(invoice_no),?,?)|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(invoice_no),?)) as int)+1 as text),4,'0') END AS invoice_no " + " FROM miscinvoice_hdr where invoice_no like ?";

	public static String SAVE_GENERAL_INVOICE_HDR = "Insert into GeneralInvoice_hdr (INVOICE_NO,INVOICE_DT,BLRELATED,DFRELATED,CUSTOMER,INV_QUOTATION,SUBJECT,CURRENCY,EXCHANGE_RATE,VOYAGE_CODE,SECTOR,TUES_20,TUES_40,BC_AMOUNT,TC_AMOUNT,MLO,VESSEL,POL,POD,GI_COMPANY_CODE,QUOTATION_NO,CREATED_BY,CREATED_DT,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,FPOD,mode,subslot,work_order,local_amt_aed) "
			+ "values (?,TO_DATE(?,'DD-MM-YY'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?) ";

	public static String SAVE_GENERAL_INVOICE_DRAFT_HDR = "Insert into GeneralInvoice_hdr_draft (INVOICE_NO,INVOICE_DT,BLRELATED,DFRELATED,CUSTOMER,INV_QUOTATION,SUBJECT,CURRENCY,EXCHANGE_RATE,VOYAGE_CODE,SECTOR,TUES_20,TUES_40,BC_AMOUNT,TC_AMOUNT,MLO,VESSEL,POL,POD,GI_COMPANY_CODE,QUOTATION_NO,CREATED_BY,CREATED_DT,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,FPOD,mode) "
			+ "values (?,TO_DATE(?,'DD-MM-YY'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?) ";

	public static String SAVE_GENERAL_INVOICE_HDR_DRAFT = "Insert into GeneralInvoice_hdr_draft (INVOICE_NO,INVOICE_DT,BLRELATED,DFRELATED,CUSTOMER,INV_QUOTATION,SUBJECT,CURRENCY,EXCHANGE_RATE,VOYAGE_CODE,SECTOR,TUES_20,TUES_40,BC_AMOUNT,TC_AMOUNT,MLO,VESSEL,POL,POD,GI_COMPANY_CODE,QUOTATION_NO,CREATED_BY,CREATED_DT,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,FPOD,mode,work_order_draft) "
			+ "values (?,TO_DATE(?,'DD-MM-YY'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?) ";

	public static String SAVE_MISC_INVOICE_HDR = "Insert into miscinvoice_hdr (INVOICE_NO,INVOICE_DT,BLRELATED,CUSTOMER,INV_QUOTATION,SUBJECT,CURRENCY,EXCHANGE_RATE,VOYAGE_CODE,SECTOR,TUES_20,TUES_40,BC_AMOUNT,TC_AMOUNT,MLO,VESSEL,POL,POD,GI_COMPANY_CODE,QUOTATION_NO,CREATED_BY,CREATED_DT,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,FPOD) "
			+ "values (?,TO_DATE(?,'DD-MM-YY'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?) ";

	public static String SAVE_GENERAL_INVOICE_DTL = "insert into GeneralInvoice_dtl (INVOICE_NO,SL_NO,PARTICULARS,DESCRIPTION,BC_AMOUNT,TC_AMOUNT,SUB_ACCOUNT_CODE,vessel,sector,voyage,EMPLOYEE,PORT,PORT_SEQUENCE,DEPARTMENT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COST_CENTER,COMPANY,QUANTITY_GO,QUANTITY_FO,vat_type,vat_perc,vat_ex_rate,vat_tc,vat_bc,vat_aed,local_amt_aed)values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String SAVE_GENERAL_INVOICE_DRAFT_DTL = "insert into GeneralInvoice_dtl_draft (INVOICE_NO,SL_NO,PARTICULARS,DESCRIPTION,BC_AMOUNT,TC_AMOUNT,SUB_ACCOUNT_CODE,vessel,sector,voyage,EMPLOYEE,PORT,PORT_SEQUENCE,DEPARTMENT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COST_CENTER,COMPANY,QUANTITY_GO,QUANTITY_FO,vat_type,vat_perc,vat_ex_rate,vat_tc,vat_bc,vat_aed)values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String SAVE_GENERAL_INVOICE_DTL_DRAFT = "insert into GeneralInvoice_dtl_draft (INVOICE_NO,SL_NO,PARTICULARS,DESCRIPTION,BC_AMOUNT,TC_AMOUNT,SUB_ACCOUNT_CODE,vessel,sector,voyage,EMPLOYEE,PORT,PORT_SEQUENCE,DEPARTMENT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COST_CENTER,COMPANY,QUANTITY_GO,QUANTITY_FO,vat_type,vat_perc,vat_ex_rate,vat_tc,vat_bc,vat_aed)values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String SAVE_MISC_INVOICE_DTL = "insert into miscinvoice_dtl (INVOICE_NO,SL_NO,particulars,DESCRIPTION,narrationgl,BC_AMOUNT,TC_AMOUNT,vessel,sector,voyage,EMPLOYEE,PORT,PORT_SEQUENCE,DEPARTMENT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COST_CENTER,COMPANY,QUANTITY_GO,QUANTITY_FO,vat_type,vat_perc,vat_ex_rate,vat_tc,vat_bc,vat_aed)values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String VIEWUPDATEBL = "select bl_no from GENERAL_INVOICE_BL where invoice_no = ?";

	public static String getGeneralInvoiceDetailList = " SELECT SL_NO as slNo, PARTICULARS as accountHead, DESCRIPTION as narration, BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, "
			+ " VESSEL as vesselCode,VOYAGE as voyageCode ,SECTOR as sectorCode, "
			+ " SUB_ACCOUNT_CODE as subGrpCode ,SL_NO as siNo , SUB_ACCOUNT_CODE as subAccountCode,EMPLOYEE as employeeCode, "
			+ " PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ " QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
			+ " DEPARTMENT as departmentCode FROM generalinvoice_dtl where invoice_no=? order by siNo asc ";

	public static String GETCOMPANYUSERLIST = "select CU.COMPANY_CODE as id,CM.COMPANY_NAME as text,IS_PRIMARY as baseCompany "
			+ " from COMPANY_USER CU left join COMPANY_MASTER CM on CM.COMPANY_CODE = CU.COMPANY_CODE " + " WHERE USER_ID=? and CM.company_code='C0001'";

	public static String GET_COMPANY_CURRENCY = "select CURRENCY from COMPANY_MASTER WHERE COMPANY_CODE=?";

	public static String GET_BL_NO_SIGI = "	select bl_no from general_invoice_bl where invoice_no =?";

	public static String GET_BL_NO_SIGI_DRAFT = "	select bl_no from general_invoice_bl_draft where invoice_no =?";

	public static final String UPDATE_GENERAL_INVOICE_HDR = "UPDATE GENERALINVOICE_HDR SET INVOICE_DT=TO_DATE(?,'DD/MM/YYYY'), BLRELATED=?,DFRELATED=?, CUSTOMER=?, "
			+ "SUBJECT=?,CURRENCY=?,EXCHANGE_RATE=?,VOYAGE_CODE=?,SECTOR=?,TUES_20=?,TUES_40=?, "
			+ "BC_AMOUNT=?,TC_AMOUNT=?,MLO=?,VESSEL=?,POL=?,POD=?,GI_COMPANY_CODE=?,QUOTATION_NO=?,MODIFIED_BY=?,MODIFIED_DT=SYSDATE " + "WHERE INVOICE_NO=?";

	public static final String DELETE_GENERAL_INVOICE_DTL = "DELETE from GENERALINVOICE_DTL WHERE INVOICE_NO=? ";

	public static final String DELETE_MISC_INVOICE_DTL = "DELETE from miscinvoice_dtl WHERE INVOICE_NO=? ";

	public static final String DELETE_GENERAL_INVOICE_FILE = "delete from quotation_files where quotation_no = ? ";

	public static final String DELETE_GENERAL_INVOICE_HDR = "DELETE from GENERALINVOICE_HDR WHERE INVOICE_NO=? ";

	public static final String DELETE_GENERAL_INVOICE_BL = "DELETE from GENERAL_INVOICE_BL WHERE INVOICE_NO=? ";
	public static final String DELETE_GENERAL_INVOICE_BL_DF = "DELETE from general_invoice_bl_df WHERE INVOICE_NO=? ";
	public static final String DELETE_GI_GENERAL_LEDGER_ENTRY = "delete from general_ledger where particulars = ? ";

	public static final String GET_ACCOUNT_HEAD_WITH_MLO_CODE = "select ACCT_HEAD_CODE from vbusiness_associate where COMPANY_CODE = ? ";

	public static final String GET_GENERAL_INVOICE_HDR_VIEW =  ""
			+ "select null_or_empty(payer.vat_no,' - ') vatno,genhdr.invoice_no as invoiceNo, TO_CHAR(genhdr.Invoice_dt,'DD/MM/YYYY') as invoiceDate, "
			+ "			  Genhdr.CUSTOMER as customerCode, Genhdr.CUSTOMER||'-'||mlo.MLO_NAME customerName,genhdr.inv_quotation as QuotationNumber, "
			+ "			 case when (Genhdr.GI_COMPANY_CODE='C0029' and Genhdr.CUSTOMER='C01022' and Genhdr.MLO like 'V%') then vendor.vendor_address else payer.PAYER_ADDRESS end as customerAddress, "
			+ "				case when (Genhdr.GI_COMPANY_CODE='C0029' and Genhdr.CUSTOMER='C01022' and Genhdr.MLO like 'V%') then vendor.vendor_address1 else payer.PAYER_ADDRESS1 end as customerAddress1, "
			+ "				case when (Genhdr.GI_COMPANY_CODE='C0029' and Genhdr.CUSTOMER='C01022' and Genhdr.MLO like 'V%') then vendor.vendor_off_tel_num else payer.payer_Off_Tel_Num end as customerPhoneNo, "
			+ "				case when (Genhdr.GI_COMPANY_CODE='C0029' and Genhdr.CUSTOMER='C01022' and Genhdr.MLO like 'V%') then vendor.vendor_fax_num else  payer.payer_Fax_Num end as customerFaxNo, "
			+ "				case when (Genhdr.GI_COMPANY_CODE='C0029' and Genhdr.CUSTOMER='C01022' and Genhdr.MLO like 'V%') then vendor.vendor_email else payer.payer_Email end as customerEmail, Genhdr.MLO as mloCode, "
			+ "				case when (Genhdr.GI_COMPANY_CODE='C0029' and Genhdr.CUSTOMER='C01022' and Genhdr.MLO like 'V%') then vendor.vendor_name else Genhdr.MLO||'-'||payer.PAYER_NAME end as mloName, payer.PAYER_NAME as mloName1, "
			+ "			 curr.CURRENCY_CODE as currencyName, Genhdr.exchange_rate as exchangeRate, "
			+ "			 null_or_empty((select sum(tc_amount) from generalinvoice_dtl where invoice_no=genhdr.invoice_no and  particulars   in (select tax_account_id from tax)),0) totvattcamount, "
			+ "			 null_or_empty((select sum(bc_amount) from generalinvoice_dtl where invoice_no=genhdr.invoice_no and  particulars in (select tax_account_id from tax)),0) totvatbcamount, "
			+ "			  Genhdr.tues_20 as unit20, Genhdr.tues_40 as unit40, "
			+ "			  coalesce(Genhdr.voyage_code,'') as voyage,Genhdr.vessel as vesselCode, coalesce(vess.vessel_name,'') as vesselName,Genhdr.sector as serviceName, (Genhdr.BC_AMOUNT-null_or_empty((select sum(bc_amount) from generalinvoice_dtl where invoice_no=genhdr.invoice_no and  particulars in (select tax_account_id from tax)),0)) as totalBCamount, "
			+ "			  (Genhdr.TC_AMOUNT -null_or_empty((select sum(tc_amount) from generalinvoice_dtl where invoice_no=genhdr.invoice_no and  particulars   in (select tax_account_id from tax)),0)) as totalTCamount, Genhdr.pol, Genhdr.pod, Genhdr.subject as subject, "
			+ "			  Genhdr.GI_COMPANY_CODE as companyCode, Genhdr.GI_COMPANY_CODE||'-'||comp.company_name companyName, Comp.Address companyAddress, "
			+ "			  Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency, "
			+ "			 Comp.country as location, payer.payment_center_country as payerPaymentCenter, "
			+ "			  genhdr.BLRELATED as blRelated,genhdr.DFRELATED as dfRelated,COALESCE(gibl.bl_no,'') || COALESCE(gibl1.bl_no,'')||coalesce(replace(gibl1.loadingNo,',',' '),'') as bl,  coalesce(replace(gibl1.loadingNo,',',' '),'') as loadingNo, "
			+ "			 null_or_empty(TO_CHAR(lo.sailing_dt ,'DD/MM/YYYY'),TO_CHAR(dq.df_sailing_date  ,'DD/MM/YYYY')) as sailingDate ,emp_name as invoiceCreatedUser,emp.company_code userCompCode,genhdr.fpod ,lo.wo_no,genhdr.work_order as workOrder, "
			+ "			 case when null_or_empty(cc.gi_invoice_no) then 'false' else 'true' end as ccFlag,coalesce(to_char(genhdr.created_dt,'dd/mm/yyyy'),to_char(ghd.created_dt,'dd/mm/yyyy')) as createdt, "
			+ "			 to_char(genhdr.created_dt,'dd/mm/yyyy') as posteddate,qr_code_file_name qrcodefilename,qr_code_path qrcodepath,qr_code qrcode from generalinvoice_hdr genhdr "
			+ "			   left join generalinvoice_hdr_draft ghd on ghd.invoice_no=genhdr.invoice_no "
			+ "			   LEFT JOIN GENERAL_INVOICE_BL gibl on gibl.invoice_no = genhdr.invoice_no "
			+ "			   LEFT JOIN GENERAL_INVOICE_BL_df gibl1 on gibl1.invoice_no = genhdr.invoice_no "
			+ "			   JOIN currency_master curr on Curr.Currency_Code = Genhdr.Currency "
			+ "			   JOIN MLO_MASTER mlo on Mlo.Mlo_Code = Genhdr.Customer "
			+ "			  LEFT JOIN PAYER_MASTER payer on payer.acct_head_code = Genhdr.MLO "
			+ "			  LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = Genhdr.GI_COMPANY_CODE "
			+ "			  LEFT JOIN employee_master emp on emp.emp_id = genhdr.created_by "
			+ "			  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Genhdr.vessel "
			+ "			  left join bill_of_lading_hdr bol on bol.bl_no=  gibl.bl_no "
			+ "			  left join loading_summary lo on lo.loading_id=bol.loading_no "
			+ "			  LEFT JOIN VENDOR_MASTER vendor on vendor.acct_head_code = Genhdr.MLO "
			+ "			 left join df_quotation dq on dq.quotation_no = genhdr.inv_quotation "
			+ "			 LEFT JOIN Coastal_commission cc on cc.gi_invoice_no = genhdr.invoice_no "
			+ "          left join E_INVOICE_SUBMISSION eis on eis.invoice_no= genhdr.invoice_no "
			+ "			 where Genhdr.currency = curr.CURRENCY_CODE and genhdr.invoice_no = ?";
	
	public static final String GET_LOAD_VOYAGE="select distinct curr_voyage as loadvoyage from TRANS_DISCHARGE_LOAD where stack_usage_id=? limit 1";

	public static final String GET_GENERAL_INVOICE_HDR_VIEW_DRAFT = "  select null_or_empty(payer.vat_no,' - ') vatno,genhdr.invoice_no as invoiceNo, TO_CHAR(genhdr.Invoice_dt,'DD/MM/YYYY') as invoiceDate,   "
			+ "  Genhdr.CUSTOMER as customerCode, mlo.MLO_NAME customerName, inv_quotation as QuotationNumber,payer.PAYER_ADDRESS customerAddress,  payer.PAYER_ADDRESS1 customerAddress1,  "
			+ "  payer.payer_Off_Tel_Num customerPhoneNo, payer.payer_Fax_Num customerFaxNo,     "
			+ "  payer.payer_Email customerEmail, Genhdr.MLO as mloCode, payer.PAYER_NAME as mloName, curr.CURRENCY_CODE as currencyName, Genhdr.exchange_rate as exchangeRate,   "
			+ " null_or_empty((select sum(tc_amount) from generalinvoice_dtl_draft where invoice_no=genhdr.invoice_no and  particulars   in (select tax_account_id from tax)),0) totvattcamount, "
			+ "null_or_empty((select sum(bc_amount) from generalinvoice_dtl_draft where invoice_no=genhdr.invoice_no and  particulars in (select tax_account_id from tax)),0) totvatbcamount, "
			+ "  Genhdr.tues_20 as unit20, Genhdr.tues_40 as unit40,          "
			+ "  Genhdr.voyage_code as voyage,Genhdr.vessel as vesselCode, coalesce(vess.vessel_name,'') as vesselName,Genhdr.sector as serviceName, (Genhdr.BC_AMOUNT-null_or_empty((select sum(bc_amount) from generalinvoice_dtl_draft where invoice_no=genhdr.invoice_no and  particulars in (select tax_account_id from tax)),0)) as totalBCamount,   "
			+ "  (Genhdr.TC_AMOUNT -null_or_empty((select sum(tc_amount) from generalinvoice_dtl_draft where invoice_no=genhdr.invoice_no and  particulars   in (select tax_account_id from tax)),0)) as totalTCamount, Genhdr.pol, Genhdr.pod, Genhdr.subject as subject,     "
			+ "   Genhdr.GI_COMPANY_CODE as companyCode, comp.company_name companyName, Comp.Address companyAddress,  "
			+ "  Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency,"
			+ " Comp.country as location, payer.payment_center_country as payerPaymentCenter,   "
			+ "  BLRELATED as blRelated,DFRELATED as dfRelated,COALESCE(gibl.bl_no,'') as bl,TO_CHAR(lo.sailing_dt ,'DD/MM/YYYY') as sailingDate,emp_name as invoiceCreatedUser,genhdr.fpod,genhdr.work_order_draft as workOrder    from generalinvoice_hdr_draft genhdr  "
			+ "   LEFT JOIN GENERAL_INVOICE_BL_draft gibl on gibl.invoice_no = genhdr.invoice_no   "
			+ "   LEFT JOIN currency_master curr on Curr.Currency_Code = Genhdr.Currency    "
			+ "   LEFT JOIN MLO_MASTER mlo on Mlo.Mlo_Code = Genhdr.Customer    LEFT JOIN PAYER_MASTER payer on payer.acct_head_code = Genhdr.MLO    "
			+ "  LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = Genhdr.GI_COMPANY_CODE   " + "  LEFT JOIN employee_master emp on emp.emp_id = genhdr.created_by       "
			+ "  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Genhdr.vessel " + "  left join bill_of_lading_hdr bol on bol.bl_no=  gibl.bl_no"
			+ "  left join loading_summary lo on lo.loading_id=bol.loading_no    " + "  where Genhdr.currency = curr.CURRENCY_CODE and genhdr.invoice_no = ?";

	public static final String GET_GENERAL_INVOICE_HDR_VIEW2 = "  select genhdr.invoice_no as invoiceNo, TO_CHAR(genhdr.Invoice_dt,'DD/MM/YYYY') as invoiceDate,   "
			+ "  Genhdr.CUSTOMER as customerCode, mlo.MLO_NAME customerName, payer.PAYER_ADDRESS customerAddress,  payer.PAYER_ADDRESS1 customerAddress1,  "
			+ "  payer.payer_Off_Tel_Num customerPhoneNo, payer.payer_Fax_Num customerFaxNo,     "
			+ "  payer.payer_Email customerEmail, Genhdr.MLO as mloCode, payer.PAYER_NAME as mloName, curr.CURRENCY_CODE as currencyName, Genhdr.exchange_rate as exchangeRate,   "
			+ "  Genhdr.tues_20 as unit20, Genhdr.tues_40 as unit40,          "
			+ "  Genhdr.voyage_code as voyage,Genhdr.vessel as vesselCode, coalesce(vess.vessel_name,'') as vesselName,Genhdr.sector as serviceName, Genhdr.BC_AMOUNT as totalBCamount,   "
			+ "  Genhdr.TC_AMOUNT as totalTCamount, Genhdr.pol, Genhdr.pod, Genhdr.subject as subject,     "
			+ "   (CASE WHEN Genhdr.GI_COMPANY_CODE = 'C0015' THEN (CASE WHEN genhdr.invoice_no LIKE 'DGI%' THEN 'C0001' ELSE 'C0003' END) ELSE Genhdr.GI_COMPANY_CODE END) as companyCode, comp.company_name companyName, Comp.Address companyAddress,  "
			+ "  Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency,"
			+ " (CASE WHEN Genhdr.GI_COMPANY_CODE = 'C0015' THEN (CASE WHEN genhdr.invoice_no LIKE 'DGI%' THEN 'DUBAI' ELSE 'SINGAPORE' END) ELSE Comp.country END) as location,   "
			+ "  BLRELATED as blRelated,COALESCE(gibl.bl_no,'') as bl,TO_CHAR(lo.sailing_dt ,'DD/MM/YYYY') as sailingDate,emp_name as invoiceCreatedUser     from generalinvoice_hdr genhdr  "
			+ "   LEFT JOIN GENERAL_INVOICE_BL gibl on gibl.invoice_no = genhdr.invoice_no   " + "   LEFT JOIN currency_master curr on Curr.Currency_Code = Genhdr.Currency    "
			+ "   LEFT JOIN MLO_MASTER mlo on Mlo.Mlo_Code = Genhdr.Customer    LEFT JOIN PAYER_MASTER payer on payer.acct_head_code = Genhdr.MLO    "
			+ "  LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = Genhdr.GI_COMPANY_CODE   " + "  LEFT JOIN employee_master emp on emp.emp_id = genhdr.created_by       "
			+ "  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Genhdr.vessel " + "  left join bill_of_lading_hdr bol on bol.bl_no=  gibl.bl_no"
			+ "  left join loading_summary lo on lo.loading_id=bol.loading_no    " + "  where Genhdr.currency = curr.CURRENCY_CODE and genhdr.invoice_no = ?";

//	public static final String GET_GENERAL_INVOICE_DTL_VIEW = "SELECT SL_NO as slNo, PARTICULARS as accountHead,PARTICULARS||'-'||ahm.acct_head_name accountHeadName, DESCRIPTION as narration,(select particulars||'-'|| ahm.acct_head_name from generalinvoice_dtl LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1) vatAccount, "
//			+ " case when vat_tc is null or vat_tc =0 then  null_or_empty((select tc_amount from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1),0) else vat_tc end vattcamount, "
//			+ " case when vat_bc is null or vat_bc =0 then  null_or_empty((select bc_amount from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1),0) else vat_bc end vatbcamount, "
//			+ " case when vat_type is null or vat_type='' then case when PARTICULARS ='40000001' and (select count(*) from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 and tc_amount<>0 and bc_amount<>0)>0 then 'SR  @ 5 %' else (select tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where tax_account_id in ((select PARTICULARS from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1)) limit 1) end else vat_type ||' @ '||vat_perc||' % ' end vattype, "
//			+ "			BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, VESSEL as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName, VOYAGE as voyageCode ,SECTOR as sectorCode, serv.Sector_Name sectorName, "
//			+ "			sg.Sub_group_Acct_Code as subGroupCode, sg.sub_group_acct_name subGroupName, "
//			+ "			SUB_ACCOUNT_CODE as subAccountCode,SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName, "
//			+ "			EMPLOYEE as employeeCode, PORT as portCode,AGENT as agentCode,gidtl.LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
//			+ "			DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
//			+ "			QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
//			+ "			DEPARTMENT as departmentCode FROM generalinvoice_dtl gidtl  LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS "
//			+ "			LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
//			+ "			left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
//			+ "			left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
//			+ "			LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
//			+ "			LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = gidtl.Vessel  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = gidtl.Voyage "
//			+ "			LEFT JOIN Sector_Master serv on serv.Sector_Code = gidtl.SECTOR  where invoice_no=?  and  PARTICULARS not in (select tax_account_id from tax) "
//			+ "			order by SL_NO asc";
	
	public static final String GET_GENERAL_INVOICE_DTL_VIEW = "SELECT distinct gidtl.SL_NO as slNo, PARTICULARS as accountHead,PARTICULARS||'-'||ahm.acct_head_name accountHeadName, DESCRIPTION as narration,(select particulars||'-'|| ahm.acct_head_name from generalinvoice_dtl LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1) vatAccount, "
			+ " case when vat_tc is null or vat_tc =0 then  null_or_empty((select tc_amount from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1),0) else vat_tc end vattcamount, "
			+ " case when vat_bc is null or vat_bc =0 then  null_or_empty((select bc_amount from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1),0) else vat_bc end vatbcamount, "
			+ " case when vat_type is null or vat_type='' then case when PARTICULARS ='40000001' and (select count(*) from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 and tc_amount<>0 and bc_amount<>0)>0 then 'SR  @ 5 %' else (select tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where tax_account_id in ((select PARTICULARS from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1)) limit 1) end else vat_type ||' @ '||vat_perc||' % ' end vattype, "
			+ "			BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, VESSEL as vesselCode,COALESCE(vess.Vessel_Name,sv.vessel_name, '') as vesselName, VOYAGE as voyageCode ,SECTOR as sectorCode, COALESCE(serv.Sector_Name, sv.sectorname, '') AS sectorName, "
			+ "			sg.Sub_group_Acct_Code as subGroupCode, sg.sub_group_acct_name subGroupName, "
			+ "			SUB_ACCOUNT_CODE as subAccountCode,SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName, "
			+ "			EMPLOYEE as employeeCode,case when null_or_empty(gidtl.PORT_SEQUENCE)=false then gidtl.PORT_SEQUENCE||'-'||PORT else PORT end as portCode,AGENT as agentCode,gidtl.LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ "			DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ "			QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,gidtl.PORT_SEQUENCE as portSequence , "
			+ "			DEPARTMENT as departmentCode, COALESCE(gidtl.PORT_SEQUENCE||'-'||PORT,'') as pol, COALESCE(ccd.pod_sequence||'-'||ccd.pod_code,'') as pod,vat_type as vattypeNew,gidtl.local_amt_aed as localAmount FROM generalinvoice_dtl gidtl  LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS "
			+ "			LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "			left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "			left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "			LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "			LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = gidtl.Vessel  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = gidtl.Voyage LEFT JOIN SAFEEN_VOYAGE SV on SV.VOYAGE_ID=gidtl.Voyage"
			+ "			LEFT JOIN Sector_Master serv on serv.Sector_Code = gidtl.SECTOR  "
			+ "         LEFT JOIN Coastal_commission cc on cc.gi_invoice_no = invoice_no "
			+ "			LEFT JOIN Coastal_commission_dtl ccd on ccd.cc_invoice_no = cc.cc_invoice_no and ccd.actual_amount = bc_amount "
			+ "         where invoice_no=?  and  PARTICULARS not in (select tax_account_id from tax) order by gidtl.SL_NO asc";

	public static final String GET_GENERAL_INVOICE_DTL_VIEW_HAP = "SELECT SL_NO as slNo, PARTICULARS as accountHead,ahm.acct_head_name accountHeadName, DESCRIPTION as narration,(select particulars||'-'|| ahm.acct_head_name from generalinvoice_dtl LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1) vatAccount, "
			+ " case when vat_tc is null or vat_tc =0 then  null_or_empty((select tc_amount from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1),0) else vat_tc end vattcamount, "
			+ " case when vat_bc is null or vat_bc =0 then  null_or_empty((select bc_amount from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1),0) else vat_bc end vatbcamount, "
			+ " case when vat_type is null or vat_type='' then case when PARTICULARS ='40000001' and (select count(*) from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 and tc_amount<>0 and bc_amount<>0)>0 then 'SR  @ 5 %' else (select tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where tax_account_id in ((select PARTICULARS from generalinvoice_dtl where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1)) limit 1) end else vat_type ||' @ '||vat_perc||' % ' end vattype, "
			+ "			BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, VESSEL as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName, VOYAGE as voyageCode ,SECTOR as sectorCode, serv.Sector_Name sectorName, "
			+ "			sg.Sub_group_Acct_Code as subGroupCode, sg.sub_group_acct_name subGroupName, "
			+ "			SUB_ACCOUNT_CODE as subAccountCode,SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName, "
			+ "			EMPLOYEE as employeeCode, PORT as portCode,AGENT as agentCode,gidtl.LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ "			DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ "			QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
			+ "			DEPARTMENT as departmentCode FROM generalinvoice_dtl gidtl  LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS "
			+ "			LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "			left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "			left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "			LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "			LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = gidtl.Vessel  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = gidtl.Voyage "
			+ "			LEFT JOIN Sector_Master serv on serv.Sector_Code = gidtl.SECTOR  where invoice_no=?  and  PARTICULARS not in (select tax_account_id from tax) "
			+ "			order by PARTICULARS asc";

	public static final String GET_GENERAL_INVOICE_DTL_VIEW_DRAFT = "SELECT SL_NO as slNo, PARTICULARS as accountHead, ahm.acct_head_name accountHeadName, DESCRIPTION as narration,(select particulars||'-'|| ahm.acct_head_name from generalinvoice_dtl_draft LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1) vatAccount, "
			+ " case when vat_tc is null or vat_tc =0 then  null_or_empty((select tc_amount from generalinvoice_dtl_draft where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1),0) else vat_tc end vattcamount, "
			+ " case when vat_bc is null or vat_bc =0 then  null_or_empty((select bc_amount from generalinvoice_dtl_draft where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 limit 1),0) else vat_bc end vatbcamount, "
			+ " case when vat_type is null or vat_type='' then case when PARTICULARS ='40000001' and (select count(*) from generalinvoice_dtl_draft where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 and tc_amount<>0 and bc_amount<>0)>0 then 'SR  @ 5 %' else (select tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where tax_account_id in ((select PARTICULARS from generalinvoice_dtl_draft where invoice_no=gidtl.invoice_no and  DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1)) limit 1) end else vat_type ||' @ '||vat_perc||' % ' end vattype, "
			+ "			BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, VESSEL as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName, VOYAGE as voyageCode ,SECTOR as sectorCode, serv.Sector_Name sectorName, "
			+ "			sg.Sub_group_Acct_Code as subGroupCode, sg.sub_group_acct_name subGroupName, "
			+ "			SUB_ACCOUNT_CODE as subAccountCode,  COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName, "
			+ "			EMPLOYEE as employeeCode, PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ "			DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ "			QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
			+ "			DEPARTMENT as departmentCode FROM generalinvoice_dtl_draft gidtl  LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS "
			+ "			LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "			left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "			left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "			LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "			LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = gidtl.Vessel  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = gidtl.Voyage "
			+ "			LEFT JOIN Sector_Master serv on serv.Sector_Code = gidtl.SECTOR  where invoice_no=?  and  PARTICULARS not in (select tax_account_id from tax) "
			+ "			order by SL_NO asc";

	/*
	 * "SELECT SL_NO as slNo, PARTICULARS as accountHead, ahm.acct_head_name accountHeadName, DESCRIPTION as narration, "
	 * +
	 * "BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, VESSEL as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName, VOYAGE as voyageCode ,SECTOR as sectorCode, serv.Sector_Name sectorName, "
	 * +
	 * "sg.Sub_group_Acct_Code as subGroupCode, sg.sub_group_acct_name subGroupName, "
	 * +
	 * "SUB_ACCOUNT_CODE as subAccountCode,  COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName, "
	 * +
	 * "EMPLOYEE as employeeCode, PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
	 * +
	 * "DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
	 * +
	 * "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
	 * + "DEPARTMENT as departmentCode FROM generalinvoice_dtl gidtl " +
	 * "LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS "
	 * +
	 * "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
	 * +
	 * "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
	 * +
	 * "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
	 * +
	 * "LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
	 * + "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = gidtl.Vessel " +
	 * "LEFT JOIN Voyage  on Voyage.VOYAGE_ID = gidtl.Voyage " +
	 * "LEFT JOIN Sector_Master serv on serv.Sector_Code = gidtl.SECTOR " +
	 * "where invoice_no=? order by SL_NO asc";
	 */

	public static final String GET_GENERAL_INVOICE_DTL_VIEW2 = "SELECT SL_NO as slNo, PARTICULARS as accountHead, ahm.acct_head_name accountHeadName, DESCRIPTION as narration, "
			+ "BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, VESSEL as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName, VOYAGE as voyageCode ,SECTOR as sectorCode, serv.Sector_Name sectorName, "
			+ "sg.Sub_group_Acct_Code as subGroupCode, sg.sub_group_acct_name subGroupName, "
			+ "SUB_ACCOUNT_CODE as subAccountCode,  COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName, "
			+ "EMPLOYEE as employeeCode, PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ "DESIGNATION as designationCode,(CASE WHEN COMPANY = 'C0015' THEN (CASE WHEN gidtl.invoice_no LIKE 'DGI%' THEN 'C0001' ELSE 'C0003' END) ELSE COMPANY END) as companyCode,COST_CENTER as costCenter, "
			+ "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , " + "DEPARTMENT as departmentCode FROM generalinvoice_dtl gidtl "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS " + "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gidtl.Sub_Account_Code " + "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gidtl.Sub_Account_Code " + "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = gidtl.Vessel "
			+ "LEFT JOIN Voyage  on Voyage.VOYAGE_ID = gidtl.Voyage " + "LEFT JOIN Sector_Master serv on serv.Sector_Code = gidtl.SECTOR "
			+ "where invoice_no=? order by SL_NO asc";

//	public static final String GET_GENERAL_INVOICE_DTL_TOTAL = "select COALESCE(sum(TC_AMOUNT),0.0) as TC_AMOUNT,COALESCE(sum(BC_AMOUNT),0.0)as BC_AMOUNT from generalinvoice_dtl where INVOICE_NO =? and  PARTICULARS not in (select tax_account_id from tax)";

	public static final String GET_GENERAL_INVOICE_DTL_TOTAL = "select COALESCE(sum(TC_AMOUNT),0.0) as TC_AMOUNT,COALESCE(sum(BC_AMOUNT),0.0)as BC_AMOUNT from generalinvoice_dtl where INVOICE_NO =? ";

	public static final String GET_GENERAL_INVOICE_DTL_TOTAL_DRAFT = "select COALESCE(sum(TC_AMOUNT),0.0) as TC_AMOUNT,COALESCE(sum(BC_AMOUNT),0.0)as BC_AMOUNT from generalinvoice_dtl_draft where INVOICE_NO =? and  PARTICULARS not in (select tax_account_id from tax)";

	public static final String GETUSERMAILID = "select email_id from employee_master where email_id is not null and emp_id = ? ";

	public static final String GETPAYERMAILID = "select PAYER_FINANCE_EMAIL from payer_master where PAYER_FINANCE_EMAIL is not null and  acct_head_code = ?";

	public static final String GETPAYERGROUPMAILID = " select string_agg(distinct PAYER_FINANCE_EMAIL,',') PAYER_FINANCE_EMAIL from payer_master where PAYER_FINANCE_EMAIL is not null and  payer_code in  "
			+ "(select payer_code from payer_group_detail_master where payer_group_id::character varying = ?) ";

	public static final String getDetailListFromSingleInv = " SELECT row_number() OVER (ORDER BY SUR_NO) as slNo, SUR_NO as accountHead,USD as bcAmount, LOCAL as tcAmount,SUBTITLE as narration "
			+ " FROM VW_INVOICE_QTY_DESC WHERE INVOICE_NO =(SELECT INVOICE_NO FROM SINGLEINVOICE_BL_DTL WHERE BL_NO=?)";

	public static final String GET_GENERAL_INVOICE_STACK_USAGE_DTL_VIEW = "select voyage_name as voyage, customer as mloname, pol,pod, case when designation='MT' then 'MT' Else 'FULL' END  as containerType, "
			+ "container_no as containerNO, size_type as slotsize, total_Weight weight,imco,reefer_set_temp as refer, remarks "
			+ "from stack_usage,trans_discharge_load where  stack_usage.stack_usage_id=trans_discharge_load.stack_usage_id and stack_invoice_id = ? ";

	public static final String slotmessage_hdr = "SELECT VOYAGE_NO as voyage,mlo_name as mloname ,POL,POD,CONTR_TYPE as containerType,CONTAINER_NO as containerNO,SLOT_SIZE as slotsize,round(WEIGHT::numeric, 2) as weight,IMCO as imco,REFER as refer,remarks FROM INV_Container_dtls where ";

	public static final String queryforInvoicedContainers = "SELECT  sh.voyage_no as voyage,m.mlo_short_name AS mloname,sd.pol, CASE WHEN COALESCE(sd.fpod::text, ''::text) = ''::text OR sd.fpod::text = ''::text OR sd.fpod::text = ' '::text OR sd.fpod::text = '-'::text THEN sd.pod ELSE sd.fpod END AS pod, sd.contr_type as containerType,sd.container_no as containerNO,sd.slot_size as slotsize,round(sd.weight::numeric, 2) as weight,sd.clas AS imco,sd.setting AS refer, sd.remarks FROM slot_msg_hdr sh, slot_msg_dtl sd, mlo_master m, vessel_master v WHERE (sd.is_trans IS NULL OR sd.is_trans::text = ''::text OR sd.is_trans::text = 'N'::text) AND sh.slot_msg_id::text = sd.slot_msg_id::text AND sd.mlo_code::text = m.mlo_code::text AND sh.vessel_id::text = v.vessel_code::text";

	public static final String invoiceCheck = "select invoice_no from singleinvoice_bl_dtl where bl_no=?";

	public static final String invoiceCheckHAP = "select invoice_no from singleinvoice_bl_dtl where bl_no in ('?')";

	public static String GET_GENERAL_INVOICE_NO_FOR_OWNERS = "SELECT CASE WHEN MAX(invoice_no) IS NULL THEN ? ELSE rpad(MAX(invoice_no),?,?)|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(invoice_no),?)) as int)+1 as text),3,'0') END AS invoice_no " + " FROM invoice_owner_hdr where invoice_no like ?";

	public static String SAVE_GENERAL_INVOICE_HDR_FOR_OWNERS = "Insert into invoice_owner_hdr (INVOICE_NO,INVOICE_DT,BLRELATED,CUSTOMER,SUBJECT,CURRENCY,EXCHANGE_RATE,VOYAGE_CODE,SECTOR,TUES_20,TUES_40,BC_AMOUNT,TC_AMOUNT,MLO,VESSEL,POL,POD,GI_COMPANY_CODE,QUOTATION_NO,CREATED_BY,CREATED_DT,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE) "
			+ "values (?,TO_DATE(?,'DD-MM-YY'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?) ";

	public static String SAVE_GENERAL_INVOICE_DTL_FOR_OWNERS = "insert into invoice_owner_dtl (INVOICE_NO,SL_NO,PARTICULARS,DESCRIPTION,BC_AMOUNT,TC_AMOUNT,SUB_ACCOUNT_CODE,vessel,sector,voyage,EMPLOYEE,PORT,PORT_SEQUENCE,DEPARTMENT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COST_CENTER,COMPANY,QUANTITY_GO,QUANTITY_FO)values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String VIEWUPDATEBL_FOR_OWNERS = "select bl_no from invoice_owner_bl where invoice_no = ?";

	public static String GETSAILINGDATE = " select to_char(sailing_dt,'DD-MM-YYYY') as sailing_date from loading_summary where voyage_id=? and pol=? and mlo=? ";

	public static final String GETSAILINGDATE_by_bl = " select to_char(sailing_dt,'DD-MM-YYYY') as sailing_date from loading_summary where loading_id in(select loading_no from bill_of_lading_hdr where bl_no=? ) ";

	public static String update_verify = "update GeneralInvoice_hdr set is_verified = 'true',verified_by = ? where INVOICE_NO = ?";

	public static String CHECK_INVOICE_GEN_WITH_BL = "select count(*) from general_invoice_bl where bl_no =?";

	public static String CHECK_FILENAME = "select file_name from quotation_files where quotation_no=?";

	public static String GET_BL_POL = "select pol,pod,fpod from bill_of_lading_hdr where bl_no =?";

	public static final String GET_TAX = "select tsm.tax_type, tax_perc,tax_account_id from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where service_type = ? and service_provided = ? and client_type = ? and now() between from_date and  to_date ";

	public static final String GET_TAX_WITHOUT_SERVCE = "select tsm.tax_type, tax_perc,tax_account_id from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where service_type = ? and   client_type = ? and now() between from_date and  to_date and tsm.tax_type not in ('SST0','SST6')";

	public static final String GET_TAX_WITHOUT_SERVCE_MALSIYA = "select tsm.tax_type, tax_perc,tax_account_id from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where service_type = ? and   client_type = ? and now() between from_date and  to_date and tsm.tax_type in ('SST0')";

	public static final String SERVICE_TYPE = "select count(*) from account_head_master where acct_head_code = ? and service_type is not null";

	public static final String MALAYSIAN_SERVICE_TYPE_CHECK = "select count(*) from sector_master where sector_code=? and malaysia_sector='Y' ";

	public static final String CLIENT_TYPE = " select coalesce(client_type,'') from country_master where country_id in (select distinct payer_country_id from payer_master where acct_head_code  = ?)";
	public static final String GET_YEAR = "select to_char(INVOICE_DT,'YYYY') from generalinvoice_hdr where INVOICE_NO =?";

	public static String GETMISCINVOICELIST = "select * from (SELECT k.INVOICE_NO as InvoiceNo,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate,"
			+ " GET_COMPANY_NAME(CUSTOMER) as CustomerName,k.subject as Subject,  k.inv_quotation as QuotationNumber, PM.PAYER_NAME as MloName,is_verified verified,"
			+ " k.BLRELATED as BlRelated,k.vessel as VesselCode,k.voyage_code as voyage,k.GI_COMPANY_CODE as CompanyCode,coalesce(bl.bl_no,'') as bl, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView FROM miscinvoice_hdr k"
			+ " LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE LEFT JOIN general_invoice_bl bl on bl.invoice_no = k.invoice_no where form_code = ? and user_id = ? order by CREATED_DT desc) TEMP";

	public static final String GET_MISC_INVOICE_HDR_VIEW = "  select null_or_empty(payer.vat_no,' - ') vatno,genhdr.invoice_no as invoiceNo, TO_CHAR(genhdr.Invoice_dt,'DD/MM/YYYY') as invoiceDate,   "
			+ "  Genhdr.CUSTOMER as customerCode, mlo.MLO_NAME customerName, inv_quotation as QuotationNumber,payer.PAYER_ADDRESS customerAddress,  payer.PAYER_ADDRESS1 customerAddress1,  "
			+ "  payer.payer_Off_Tel_Num customerPhoneNo, payer.payer_Fax_Num customerFaxNo,     "
			+ "  payer.payer_Email customerEmail, Genhdr.MLO as mloCode, payer.PAYER_NAME as mloName, curr.CURRENCY_CODE as currencyName, Genhdr.exchange_rate as exchangeRate,   "
			+ " null_or_empty((select sum(tc_amount) from generalinvoice_dtl where invoice_no=genhdr.invoice_no and  particulars   in (select tax_account_id from tax)),0) totvattcamount, "
			+ "null_or_empty((select sum(bc_amount) from generalinvoice_dtl where invoice_no=genhdr.invoice_no and  particulars in (select tax_account_id from tax)),0) totvatbcamount, "
			+ "  Genhdr.tues_20 as unit20, Genhdr.tues_40 as unit40,          "
			+ "  Genhdr.voyage_code as voyage,Genhdr.vessel as vesselCode, coalesce(vess.vessel_name,'') as vesselName,Genhdr.sector as serviceName, (Genhdr.BC_AMOUNT-null_or_empty((select sum(bc_amount) from generalinvoice_dtl where invoice_no=genhdr.invoice_no and  particulars in (select tax_account_id from tax)),0)) as totalBCamount,   "
			+ "  (Genhdr.TC_AMOUNT -null_or_empty((select sum(tc_amount) from generalinvoice_dtl where invoice_no=genhdr.invoice_no and  particulars   in (select tax_account_id from tax)),0)) as totalTCamount, Genhdr.pol, Genhdr.pod, Genhdr.subject as subject,     "
			+ "   Genhdr.GI_COMPANY_CODE as companyCode, Genhdr.GI_COMPANY_CODE||'-'||comp.company_name companyName, Comp.Address companyAddress,  "
			+ "  Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency,"
			+ " Comp.country as location, payer.payment_center_country as payerPaymentCenter,   "
			+ "  BLRELATED as blRelated,COALESCE(gibl.bl_no,'') as bl,TO_CHAR(lo.sailing_dt ,'DD/MM/YYYY') as sailingDate,emp_name as invoiceCreatedUser,genhdr.fpod  from miscinvoice_hdr genhdr  "
			+ "   LEFT JOIN GENERAL_INVOICE_BL gibl on gibl.invoice_no = genhdr.invoice_no   " + "   LEFT JOIN currency_master curr on Curr.Currency_Code = Genhdr.Currency    "
			+ "   LEFT JOIN MLO_MASTER mlo on Mlo.Mlo_Code = Genhdr.Customer    LEFT JOIN PAYER_MASTER payer on payer.acct_head_code = Genhdr.MLO    "
			+ "  LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = Genhdr.GI_COMPANY_CODE   " + "  LEFT JOIN employee_master emp on emp.emp_id = genhdr.created_by       "
			+ "  LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Genhdr.vessel " + "  left join bill_of_lading_hdr bol on bol.bl_no=  gibl.bl_no"
			+ "  left join loading_summary lo on lo.loading_id=bol.loading_no    " + "  where Genhdr.currency = curr.CURRENCY_CODE and genhdr.invoice_no = ?";

	public static final String GET_MISC_INVOICE_DTL_VIEW = "SELECT SL_NO as slNo,DESCRIPTION as narration,narrationgl as narrationgl, " + "PARTICULARS as accountHead,"
			+ " PARTICULARS||'-'||ahm.acct_head_name accountHeadName,  "
			// + " case when vat_tc is null or vat_tc =0 then
			// null_or_empty((select tc_amount from generalinvoice_dtl where
			// invoice_no=gidtl.invoice_no and DESCRIPTION= gidtl.PARTICULARS
			// and sl_no=gidtl.sl_no+1 limit 1),0) else vat_tc end vattcamount,
			// "
			// + " case when vat_bc is null or vat_bc =0 then
			// null_or_empty((select bc_amount from generalinvoice_dtl where
			// invoice_no=gidtl.invoice_no and DESCRIPTION= gidtl.PARTICULARS
			// and sl_no=gidtl.sl_no+1 limit 1),0) else vat_bc end vatbcamount,
			// "
			// + " case when vat_type is null or vat_type='' then case when
			// PARTICULARS ='40000001' and (select count(*) from
			// generalinvoice_dtl where invoice_no=gidtl.invoice_no and
			// DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 and
			// tc_amount<>0 and bc_amount<>0)>0 then 'SR @ 5 %' else (select
			// tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm
			// inner join tax on tsm.tax_type = tax.tax_code where
			// tax_account_id in ((select PARTICULARS from generalinvoice_dtl
			// where invoice_no=gidtl.invoice_no and DESCRIPTION=
			// gidtl.PARTICULARS and sl_no=gidtl.sl_no+1)) limit 1) end else
			// vat_type ||' @ '||vat_perc||' % ' end vattype, "
			+ "			BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, VESSEL as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName, VOYAGE as voyageCode ,SECTOR as sectorCode, serv.Sector_Name sectorName, "
			// + " sg.Sub_group_Acct_Code as subGroupCode,
			// sg.sub_group_acct_name subGroupName, "
			// + " SUB_ACCOUNT_CODE as subAccountCode, "
			// + "COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') ||
			// COALESCE(payer.payer_name,'') as subAccountName, "
			+ "			EMPLOYEE as employeeCode, PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ "			DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ "			QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
			+ "			DEPARTMENT as departmentCode FROM miscinvoice_dtl gidtl " + " LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS "
			// + " LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code
			// = Ahm.Subgroup_Acct_Code "
			// + " left join mlo_master mlo on mlo.ACCT_HEAD_CODE =
			// gidtl.Sub_Account_Code "
			// + " left join Vendor_Master vend on Vend.ACCT_HEAD_CODE =
			// gidtl.Sub_Account_Code "
			// + " LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE =
			// gidtl.Sub_Account_Code "
			+ "			LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = gidtl.Vessel  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = gidtl.Voyage "
			+ "			LEFT JOIN Sector_Master serv on serv.Sector_Code = gidtl.SECTOR  where invoice_no=? "
			// + " and PARTICULARS not in (select tax_account_id from tax) "
			+ "			order by SL_NO asc";

	public static final String GET_MISC_INVOICE_DTL_TOTAL = "select COALESCE(sum(TC_AMOUNT),0.0) as TC_AMOUNT,COALESCE(sum(BC_AMOUNT),0.0)as BC_AMOUNT from miscinvoice_dtl where INVOICE_NO =? ";

	public static String EDITMISCINVOICE = " select invoice_no as InvoiceNo , TO_CHAR(a.Invoice_dt,'DD-MM-YYYY') as InvoiceDate,a.CUSTOMER as CustomerName, a.MLO as MloName, "
			+ " b.CURRENCY_CODE as CurrencyName, a.exchange_rate as ExchangeRate, a.tues_20 as Unit20, a.tues_40 as Unit40, a.voyage_code as Voyage, "
			+ " a.vessel as VesselName,a.sector as ServiceName, a.BC_AMOUNT as TotalBCamount, a.TC_AMOUNT as TotalTCamount, a.pol as Pol, "
			+ " a.pod as Pod, a.subject as Subject, a.GI_COMPANY_CODE as CompanyCode,BLRELATED as BlRelated from miscinvoice_hdr a, currency_master b "
			+ " where a.currency = b.CURRENCY_CODE and invoice_no = ?";

	public static String getMISC_INVOICE_DTL = " SELECT SL_NO as slNo,  DESCRIPTION as narration,narrationgl as narrationgl, BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, "
			+ " VESSEL as vesselCode,VOYAGE as voyageCode ,SECTOR as sectorCode, " + " SL_NO as siNo ,EMPLOYEE as employeeCode, " + "PARTICULARS as accountHead,"
			+ " ahm.acct_head_name accountHeadName,  " + " PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ " QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , " + " DEPARTMENT as departmentCode FROM miscinvoice_dtl"
			+ " LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS "

			+ " where invoice_no=? order by siNo asc ";

	public static String getMISC_INVOICE_DTL_EDIT = "SELECT SL_NO as slNo,DESCRIPTION as narration,narrationgl as narrationgl, " + "PARTICULARS as accountHead,"
			+ " ahm.acct_head_name accountHeadName,  "
			// + " case when vat_tc is null or vat_tc =0 then
			// null_or_empty((select tc_amount from generalinvoice_dtl where
			// invoice_no=gidtl.invoice_no and DESCRIPTION= gidtl.PARTICULARS
			// and sl_no=gidtl.sl_no+1 limit 1),0) else vat_tc end vattcamount,
			// "
			// + " case when vat_bc is null or vat_bc =0 then
			// null_or_empty((select bc_amount from generalinvoice_dtl where
			// invoice_no=gidtl.invoice_no and DESCRIPTION= gidtl.PARTICULARS
			// and sl_no=gidtl.sl_no+1 limit 1),0) else vat_bc end vatbcamount,
			// "
			// + " case when vat_type is null or vat_type='' then case when
			// PARTICULARS ='40000001' and (select count(*) from
			// generalinvoice_dtl where invoice_no=gidtl.invoice_no and
			// DESCRIPTION= gidtl.PARTICULARS and sl_no=gidtl.sl_no+1 and
			// tc_amount<>0 and bc_amount<>0)>0 then 'SR @ 5 %' else (select
			// tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm
			// inner join tax on tsm.tax_type = tax.tax_code where
			// tax_account_id in ((select PARTICULARS from generalinvoice_dtl
			// where invoice_no=gidtl.invoice_no and DESCRIPTION=
			// gidtl.PARTICULARS and sl_no=gidtl.sl_no+1)) limit 1) end else
			// vat_type ||' @ '||vat_perc||' % ' end vattype, "
			+ "			BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, VESSEL as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName, VOYAGE as voyageCode ,SECTOR as sectorCode, serv.Sector_Name sectorName, "
			// + " sg.Sub_group_Acct_Code as subGroupCode,
			// sg.sub_group_acct_name subGroupName, "
			// + " SUB_ACCOUNT_CODE as subAccountCode, "
			// + "COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') ||
			// COALESCE(payer.payer_name,'') as subAccountName, "
			+ "			EMPLOYEE as employeeCode, PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ "			DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ "			QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
			+ "			DEPARTMENT as departmentCode FROM miscinvoice_dtl gidtl " + " LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS "
			// + " LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code
			// = Ahm.Subgroup_Acct_Code "
			// + " left join mlo_master mlo on mlo.ACCT_HEAD_CODE =
			// gidtl.Sub_Account_Code "
			// + " left join Vendor_Master vend on Vend.ACCT_HEAD_CODE =
			// gidtl.Sub_Account_Code "
			// + " LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE =
			// gidtl.Sub_Account_Code "
			+ "			LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = gidtl.Vessel  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = gidtl.Voyage "
			+ "			LEFT JOIN Sector_Master serv on serv.Sector_Code = gidtl.SECTOR  where invoice_no=? "
			// + " and PARTICULARS not in (select tax_account_id from tax) "
			+ "			order by SL_NO asc";
	public static final String UPDATE_MISC_INVOICE_HDR = "UPDATE miscinvoice_hdr SET INVOICE_DT=TO_DATE(?,'DD/MM/YYYY'), BLRELATED=?, CUSTOMER=?, "
			+ "SUBJECT=?,CURRENCY=?,EXCHANGE_RATE=?,VOYAGE_CODE=?,SECTOR=?,TUES_20=?,TUES_40=?, "
			+ "BC_AMOUNT=?,TC_AMOUNT=?,MLO=?,VESSEL=?,POL=?,POD=?,GI_COMPANY_CODE=?,QUOTATION_NO=?,MODIFIED_BY=?,MODIFIED_DT=now() " + "WHERE INVOICE_NO=?";

	public static final String CHECK_VALID_INVOICE = "select COUNT(*) from GeneralInvoice_hdr where invoice_dt = TO_DATE(?,'DD/MM/YYYY') and customer=? and bc_amount = ? and created_by = ?";

	public static String GETACCOUNTHEAD_MISC_REVENUE = "select acct_head_code ||  ' - ' || acct_head_name as text, acct_head_code as id"
			+ " from account_head_master where acct_head_status = 'Y'  and  subgroup_acct_code like '40%'  order by acct_head_name ASC";

	public static String GETMLOLISTMISC = "SELECT PA.ACCT_HEAD_CODE as id, PA.PAYER_NAME as text,PA.PAYER_CURR_CODE as currencyCode,PA.PAYER_EXG_RATE as ExchangeRate,Payer_address as payerAddress,payer_short_name as payerShortName FROM PAYER_MASTER PA where  payer_active = 'Y'";

	public static final String INSERT_GL_C0003 = "select * from header_general_ledger_gi_new(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String GETGENERALINVOICELIST_SEARCH = "select * from (SELECT k.INVOICE_NO as InvoiceNo,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate,"
			+ " GET_COMPANY_NAME(CUSTOMER) as CustomerName,k.subject as Subject,k.pol as pol,k.pod as pod,  k.currency as currencyCode, k.exchange_rate as exchangeRate, k.tc_amount as totalTCamount, k.bc_amount as totalBCamount,  k.inv_quotation as QuotationNumber, PM.PAYER_NAME as MloName,is_verified verified,"
			+ " k.BLRELATED as BlRelated,k.vessel as VesselCode,k.voyage_code as voyage,k.GI_COMPANY_CODE as CompanyCode,coalesce(bl.bl_no,'') as bl, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView FROM GENERALINVOICE_HDR k"
			+ " LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE LEFT JOIN general_invoice_bl bl on bl.invoice_no = k.invoice_no where form_code = ? and user_id = ? ";

	public static String GETGENERALINVOICELIST_SEARCH_NEW = " select * from (SELECT k.INVOICE_NO as InvoiceNo,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate, (select e.emp_name from employee_master e where e.emp_id = k.created_by) as createdBy,"
			+ " (case when k.invoice_no in (select invoice_no from GENERALINVOICE_HDR   order by created_dt desc limit 1) then 'Y' Else 'N' End) as isLast, "
			+ " GET_COMPANY_NAME(CUSTOMER) as CustomerName,k.subject as Subject,k.pol as pol,k.pod as pod, k.currency as currencyCode, k.exchange_rate as exchangeRate, k.tc_amount as totalTCamount, k.bc_amount as totalBCamount,  k.inv_quotation as QuotationNumber, PM.PAYER_NAME as MloName,is_verified verified,"
			+ " k.BLRELATED as BlRelated,k.DFRELATED as dfRelated,k.vessel as VesselCode,k.voyage_code as voyage,k.GI_COMPANY_CODE as CompanyCode,coalesce(bl.bl_no,'')||coalesce(replace(bl1.bl_no,',',' '),'') as bl,  coalesce(replace( bl1.loadingNo,',',' '),'') as loadingNo, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView,"
			+ " k.currency as CurrencyCode, k.exchange_rate as ExchangeRate, k.tc_amount as TotalTCamount, k.bc_amount as TotalBCamount FROM GENERALINVOICE_HDR k"
			+ " LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE LEFT JOIN general_invoice_bl bl on bl.invoice_no = k.invoice_no LEFT JOIN general_invoice_bl_df bl1 on bl1.invoice_no = k.invoice_no  where form_code = ? and user_id = ? ";

	public static String GETGENERALINVOICELIST_SEARCH_NEW_SING_USR = " select * from (with a as (select invoice_no from generalinvoice_hdr   where voyage_code in (select voyage_id from voyage where sector_id in ('CISC','GALEX','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','FAS','COSMOS') or null_or_empty(mktg_flag,'')='SIN-MKTG')  union select distinct invoice_no from generalinvoice_dtl where voyage in (select voyage_id from voyage where sector_id in ('CISC','GALEX','CSC','AES','SGS') or null_or_empty(mktg_flag,'')='SIN-MKTG') ) SELECT k.INVOICE_NO as InvoiceNo,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate, (select e.emp_name from employee_master e where e.emp_id = k.created_by) as createdBy, (case when k.invoice_no in (select invoice_no from GENERALINVOICE_HDR   order by created_dt desc limit 1) then 'Y' Else 'N' End) as isLast, GET_COMPANY_NAME(CUSTOMER) as CustomerName,k.subject as Subject,k.pol as pol,k.pod as pod, k.currency as currencyCode, k.exchange_rate as exchangeRate, k.tc_amount as totalTCamount, k.bc_amount as totalBCamount,  k.inv_quotation as QuotationNumber, PM.PAYER_NAME as MloName,is_verified verified, k.BLRELATED as BlRelated,k.DFRELATED as dfRelated,k.vessel as VesselCode,k.voyage_code as voyage,k.GI_COMPANY_CODE as CompanyCode,coalesce(bl.bl_no,'')||coalesce(replace(bl1.bl_no,',',' '),'')  as bl,  coalesce(replace( bl1.loadingNo,',',' '),'') as loadingNo, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView, k.currency as CurrencyCode, k.exchange_rate as ExchangeRate, k.tc_amount as TotalTCamount, k.bc_amount as TotalBCamount FROM GENERALINVOICE_HDR k join a on k.INVOICE_NO=a.invoice_no LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE LEFT JOIN general_invoice_bl bl on bl.invoice_no = k.invoice_no  LEFT JOIN general_invoice_bl_df bl1 on bl1.invoice_no = k.invoice_no  where form_code = ? and user_id = ?  ";

	public static String GET_USER_COMPANY = "select company_code from employee_master  where emp_id  = ? ";

	public static String DELETE_HDR_DRAFT = "delete from generalinvoice_hdr_draft";
	public static String DELETE_DTL_DRAFT = "delete from generalinvoice_dtl_draft";
	public static String DELETE_BL_DRAFT = "delete from general_invoice_bl_draft";
	public static String DELETE_BL_DRAFT_DF = "delete from general_invoice_bl_df_draft";

	public static String GETACCOUNTHEADLISTGL = "select acct_head_code ||  ' - ' || acct_head_name as text, acct_head_code as id"
			+ " from account_head_master order by acct_head_name ASC";
	
	public static String GETACCOUNTHEADLISTGL_MYRA = "select acct_head_code ||  ' - ' || acct_head_name as text, acct_head_code as id"
			+ " from account_head_master where acct_head_code in('10080001','20020002','20020006','20040001','10090004') order by acct_head_name ASC";

	public static final String GETACCOUNTHEADLISTFORMALAYSIANCOMPANY="select acct_head_code ||  ' - ' || acct_head_name as text, "
			+ "acct_head_code as id from account_head_master "
			+ "where acct_head_status = 'Y' and  acct_head_for='A' "
			+ "union "
			+ "select acct_head_code ||  ' - ' || acct_head_name as text, "
			+ "acct_head_code as id from account_head_master "
			+ "where acct_head_status = 'Y' and  acct_head_code='50130013' order by acct_head_code asc";
	
	public static final String GET_GENERAL_INVOICE_DTL_TOTAL1 = "select COALESCE(sum(TC_AMOUNT),0.0) as TC_AMOUNT,COALESCE(sum(BC_AMOUNT),0.0)as BC_AMOUNT from generalinvoice_dtl where INVOICE_NO =?  and  PARTICULARS not in (select tax_account_id from tax)";

	public static final String sGetBLLOCount = " select count(*) from general_invoice_bl_df where invoice_no = ? ";

	public static final String sGetBLList = " select bl_no from general_invoice_bl_df where invoice_no = ? ";

	public static final String sGetLOList = " select loadingno from general_invoice_bl_df where invoice_no = ? ";

	public static String GETDFBlList(String voyageCode, String customer, String subslot) {
		String query = " select distinct bl_no as id ,bl_no as text  from loading_summary a join bill_of_lading_hdr b on a.loading_id=b.loading_no    where  billing_terms='DF' and voyage_id= '"
				+ voyageCode + "' " + "  and case when null_or_empty('" + subslot + "') then (null_or_empty('" + customer + "') or a.mlo = '" + customer
				+ "' )  else (null_or_empty('" + subslot + "') or a.subslot  =  '" + subslot + "' ) end "
				+ " and bl_no not in (select unnest(string_to_array(bl_no, ',')) from general_invoice_bl_df ) and a.loading_id not in (select unnest(string_to_array(loadingNo, ',')) from general_invoice_bl_df  )  ";
		System.out.println("query :" + query);
		return query;
	}

	public static String GETDFLoList(String voyageCode, String customer, String subslot) {
		String query = " select distinct loading_id as id ,loading_id as text  from loading_summary a join bill_of_lading_hdr b on a.loading_id=b.loading_no    where  billing_terms='DF' and voyage_id= '"
				+ voyageCode + "' " + "  and case when null_or_empty('" + subslot + "') then (null_or_empty('" + customer + "') or a.mlo = '" + customer
				+ "' )  else (null_or_empty('" + subslot + "') or a.subslot  =  '" + subslot + "' ) end "
				+ " and bl_no not in (select unnest(string_to_array(bl_no, ',')) from general_invoice_bl_df ) and a.loading_id not in (select unnest(string_to_array(loadingNo, ',')) from general_invoice_bl_df  )  ";
		System.out.println("query :" + query);
		return query;
	}

	public static String getDFBlListByInvoiceNo(String invoiceNo) {
		String query = " select distinct bl_no as id ,bl_no as text  from loading_summary a join bill_of_lading_hdr b on a.loading_id=b.loading_no  "
				+ " where  billing_terms='DF' and (a.mlo,voyage_id) in (select customer,voyage_code from generalinvoice_hdr where invoice_no= '" + invoiceNo + "' ) ";
		// + " and bl_no not in (select unnest(string_to_array(bl_no, ',')) from
		// general_invoice_bl_df ) and a.loading_id not in (select
		// unnest(string_to_array(loadingNo, ',')) from general_invoice_bl_df )
		// " ;
		System.out.println("query :" + query);

		return query;
	}

	public static String getDFLOListByInvoiceNo(String invoiceNo) {
		String query = " select distinct loading_id as id ,loading_id as text  from loading_summary a left join bill_of_lading_hdr b on a.loading_id=b.loading_no  "
				+ " where  billing_terms='DF' and (a.mlo,voyage_id) in (select customer,voyage_code from generalinvoice_hdr where invoice_no= '" + invoiceNo + "' ) ";
		// + " and bl_no not in (select unnest(string_to_array(bl_no, ',')) from
		// general_invoice_bl_df ) and a.loading_id not in (select
		// unnest(string_to_array(loadingNo, ',')) from general_invoice_bl_df )
		// " ;

		System.out.println("query :" + query);

		return query;
	}
	
	
	public static final String GETSIGI_INVOICE="select count(*) from generalinvoice_hdr where invoice_no like '%SIGI%' and inv_quotation like '%DF%' and subject='DF' and dfrelated='Y' and invoice_no=?";

	public static final String UPDATE_GENERAL_INVOICE_HDR_DF = "UPDATE GENERALINVOICE_HDR SET  MODIFIED_BY=?,MODIFIED_DT=now()  WHERE INVOICE_NO=? ";

	public static final String CCG_SERVICE_TYPE_CHECK = " select count(*) from generalinvoice_hdr gi inner join voyage v on v.voyage_id=gi.voyage_code where invoice_no like '%SIGI%' and invoice_no=? and null_or_empty(voyage_code)=false and v.sector_id='CSC' ";

	// Issuer profile (NORMAL / AGENT / EXPRESS) of a general invoice, resolved from its creator the same way the
	// single invoice does; EXPRESS swaps the Marsa Ocean logo for the Marsa Express letterhead on print and mail PDF.
	public static final String GET_GENERAL_INVOICE_ISSUER_PROFILE = "select p.profile_code, p.issuer_name, p.tax_registration_no, "
			+ "p.header_address, p.header_sub_title, p.footer_address, p.footer_telephone, p.footer_fax, "
			+ "p.footer_email, p.website, p.issuer_declaration, p.display_company_code, p.agent_profile "
			+ "from generalinvoice_hdr h join invoice_issuer_profile p on p.profile_code = "
			+ "get_invoice_issuer_profile(h.created_by) where h.invoice_no = ?";

	public static final String GET_DRAFT_GENERAL_INVOICE_ISSUER_PROFILE = "select p.profile_code, p.issuer_name, p.tax_registration_no, "
			+ "p.header_address, p.header_sub_title, p.footer_address, p.footer_telephone, p.footer_fax, "
			+ "p.footer_email, p.website, p.issuer_declaration, p.display_company_code, p.agent_profile "
			+ "from generalinvoice_hdr_draft h join invoice_issuer_profile p on p.profile_code = "
			+ "get_invoice_issuer_profile(h.created_by) where h.invoice_no = ?";

	public static final String CCG_SERVICE_TYPE_CHECK_DRAFT =" select count(*) from generalinvoice_hdr_draft gi inner join voyage v on v.voyage_id=gi.voyage_code where invoice_no like '%SIGI%' and invoice_no=? and null_or_empty(voyage_code)=false and v.sector_id='CSC' ";
	
	public static final String check_GI_GROUP_IN_HAP = " select count(*) from group_invoice_mapping_gi gimg where gimg.general_inv_no=? ";

	public static final String get_GI_GROUP_IN_HAP = " select distinct gimg.single_inv_no from group_invoice_mapping_gi gimg where gimg.general_inv_no=? ";

	public static final String CHECK_COUNT_WO = "select count(*) from bill_of_lading_hdr bolh left join loading_summary ls on ls.loading_id = bolh.loading_no where bl_no = ?";

	public static final String GET_WO = "select ls.wo_no from bill_of_lading_hdr bolh left join loading_summary ls on ls.loading_id = bolh.loading_no where bl_no = ?";

	public static final String getDraftList = "select gen_draft_no as draftno,to_char(draft_dt,'dd/mm/yyyy') draftdt ,mm.mlo_name CustomerName,subject Subject,bc_amount bcAmt,quotation_no QuotationNumber,draft_type as type,em.emp_name as createdName, (select count(*) from quotation_files f where f.quotation_no = gidh.gen_draft_no) as filecount,case when trim(draft_type) in ('CC') then coalesce(cc.total_provision_amount,0.0) else prov_amt end as provisionAmt from gen_invoice_draft_hdr gidh left join mlo_master mm on mm.mlo_code = gidh.customer left join employee_master em on em.emp_id = gidh.created_by left join coastal_commission cc on cc.gi_draft_no = gidh.gen_draft_no where null_or_empty(gidh.invoice_no) = true ";

	public static final String GET_GENERAL_INVOICE_Draft_HDr_View = "select gen_draft_no as draftno,blrelated as BlRelated,to_char(draft_dt,'dd/mm/yyyy') as InvoiceDate,mm.mlo_code||'-'||mm.mlo_name as CustomerName,customer as CustomerCode,subject as Subject,gidh.currency as CurrencyName,exchange_rate as ExchangeRate,voyage_code as Voyage,sector as ServiceName,tues_20 as Unit20,tues_40 as Unit40,payer as MloCode,pm.payer_code||'-'||pm.payer_name as MloName,vessel as VesselName,pol as Pol,pod as Pod,gi_company_code as CompanyCode,cm.company_code||'-'||cm.company_name as Company,quotation_no as QuotationNumber,dfrelated as dfRelated,cm.currency companyCurrency, draft_type as draftType from gen_invoice_draft_hdr gidh left outer join mlo_master mm on mm.mlo_code = gidh.customer left outer join payer_master pm on pm.acct_head_code = gidh.payer left join company_master cm on cm.company_code = gi_company_code where gen_draft_no = ?";

	public static final String GET_GENERAL_INVOICE_Draft_DTl_View = "select sl_no slNo,particulars as accountHead,ahm.acct_head_code||'-'||ahm.acct_head_name as accountHeadName,description as narration,bc_amount as bcAmount,tc_amount as tcAmount,sub_account_code as subAccountCode,voyage as voyageCode,sector as sectorCode,vessel as vesselCode from gen_invoice_draft_dtl left join account_head_master ahm on ahm.acct_head_code = particulars where gen_draft_no = ?";

	public static final String GET_GENERAL_INVOICE_Draft_DTL_TOTAL = "select COALESCE(sum(TC_AMOUNT),0.0) as TC_AMOUNT,COALESCE(sum(BC_AMOUNT),0.0)as BC_AMOUNT from gen_invoice_draft_dtl where gen_draft_no = ? and  PARTICULARS not in (select tax_account_id from tax)";

	public static final String updateinvoiceNo = "update gen_invoice_draft_hdr set invoice_no = ?,invoice_dt = to_timestamp(?,'dd/mm/yyy'),inv_status = 'Approved' where gen_draft_no = ?";

	public static final String update_gen_inv_draft = "update gen_invoice_draft_hdr set invoice_no = null,inv_status = null where invoice_no = ?";

	public static final String updateinvoiceNoInDFExcess = "update df_excess_jv_posted set df_inv_number =? , df_inv_amount = ?, df_inv_date = to_timestamp(?,'dd/mm/yyyy') where df_inv_number = ?";

	public static final String count_DFExcess = "select count(*) from df_excess_jv_posted where df_inv_number = ?";

	public static final String updateinvoiceNoInDF = "update df_jv_posted set df_invoice = ?, df_inv_amount = ?, df_inv_date = to_timestamp(?,'dd/mm/yyyy') where df_invoice = ?";

	public static String GetInvoicePrintListNew = " select distinct VW_INVOICE_QTY_DESC.sl_no,sur_id, VW_INVOICE_QTY_DESC.description, sur_desc,subtitle1 as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(VW_INVOICE_QTY_DESC.vat_aed,0) as vataed,coalesce(vat_usd,0) as vatusd,invpol,invpod, case when gd.vat_type is null or gd.vat_type='' then case when gd.PARTICULARS ='40000001' and (select count(*) from generalinvoice_dtl where invoice_no=gd.invoice_no and  DESCRIPTION= gd.PARTICULARS and sl_no=gd.sl_no+1 and tc_amount<>0 and bc_amount<>0)>0 then 'SR  @ 5 %' else (select tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where tax_account_id in ((select PARTICULARS from generalinvoice_dtl where invoice_no=gd.invoice_no and  DESCRIPTION= gd.PARTICULARS and sl_no=gd.sl_no+1)) limit 1) end else gd.vat_type ||' @ '||vat_perc||' % ' end vattype from VW_INVOICE_QTY_DESC left join group_invoice_mapping_gi gimg on gimg.single_inv_no =VW_INVOICE_QTY_DESC.invoice_no left join generalinvoice_dtl gd on gd.invoice_no=gimg.general_inv_no and VW_INVOICE_QTY_DESC.sur_no=gd.particulars where VW_INVOICE_QTY_DESC.invoice_no=? order by VW_INVOICE_QTY_DESC.sl_no,sur_id, VW_INVOICE_QTY_DESC.description, sur_desc ";

	public static String GetInvoicePrintList_group_hap_NEW = " select distinct VW_INVOICE_QTY_DESC.sl_no,sur_id, VW_INVOICE_QTY_DESC.description, sur_desc,subtitle1 as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, vat_code as vatcode,coalesce(VW_INVOICE_QTY_DESC.vat_aed,0) as vataed,coalesce(vat_usd,0) as vatusd,invpol,invpod,case when gd.vat_type is null or gd.vat_type='' then case when gd.PARTICULARS ='40000001' and (select count(*) from generalinvoice_dtl where invoice_no=gd.invoice_no and  DESCRIPTION= gd.PARTICULARS and sl_no=gd.sl_no+1 and tc_amount<>0 and bc_amount<>0)>0 then 'SR  @ 5 %' else (select tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where tax_account_id in ((select PARTICULARS from generalinvoice_dtl where invoice_no=gd.invoice_no and  DESCRIPTION= gd.PARTICULARS and sl_no=gd.sl_no+1)) limit 1) end else gd.vat_type ||' @ '||vat_perc||' % ' end vattype from VW_INVOICE_QTY_DESC left join group_invoice_mapping_gi gimg on gimg.single_inv_no =VW_INVOICE_QTY_DESC.invoice_no left join generalinvoice_dtl gd on gd.invoice_no=gimg.general_inv_no and VW_INVOICE_QTY_DESC.sur_no=gd.particulars where VW_INVOICE_QTY_DESC.invoice_no =? order by invpol,invpod,VW_INVOICE_QTY_DESC.sl_no,sur_id, VW_INVOICE_QTY_DESC.description, sur_desc ";

	public static String GetInvoicePrintListLumpSum = " select distinct sur_id, vw_invoice_qty_lsum.description, sur_desc,subtitle as voyageIdwithhdr,substr(sur_desc,4,length(sur_desc)-7)  as accountHead,local as amountaed , usd  as amountusd , sur_name as surid, GET_PORT_ISO(POL) as pol, GET_PORT_ISO(POD) as pod, case when gd.vat_type is null or gd.vat_type='' then case when gd.PARTICULARS ='40000001' and (select count(*) from generalinvoice_dtl where invoice_no=gd.invoice_no and  DESCRIPTION= gd.PARTICULARS and sl_no=gd.sl_no+1 and tc_amount<>0 and bc_amount<>0)>0 then 'SR  @ 5 %' else (select tax_code||' @ '||tax_perc||' % ' from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where tax_account_id in ((select PARTICULARS from generalinvoice_dtl where invoice_no=gd.invoice_no and  DESCRIPTION= gd.PARTICULARS and sl_no=gd.sl_no+1)) limit 1) end else gd.vat_type ||' @ '||vat_perc||' % ' end vattype from vw_invoice_qty_lsum left join group_invoice_mapping_gi gimg on gimg.single_inv_no =vw_invoice_qty_lsum.invoice_no left join generalinvoice_dtl gd on gd.invoice_no=gimg.general_inv_no and vw_invoice_qty_lsum.sur_no=gd.particulars where vw_invoice_qty_lsum.invoice_no =? order by sur_id, vw_invoice_qty_lsum.description, sur_desc ";

	public static String getDraftFilterList = "select gen_draft_no as draftno,to_char(draft_dt,'dd/mm/yyyy') draftdt ,mm.mlo_name CustomerName,subject Subject,bc_amount bcAmt,quotation_no QuotationNumber,draft_type type,em.emp_name as createdName, (select count(*) from quotation_files f where f.quotation_no = gidh.gen_draft_no) as filecount, case when trim(draft_type) in ('CC') then coalesce(cc.total_provision_amount,0.0) else prov_amt end as provisionAmt from gen_invoice_draft_hdr gidh left join mlo_master mm on mm.mlo_code = gidh.customer left join employee_master em on em.emp_id = gidh.created_by left join coastal_commission cc on cc.gi_draft_no = gidh.gen_draft_no where draft_type = ? and null_or_empty(gidh.invoice_no) = true ";

	public static String getMloListNew = " SELECT  ACCT_HEAD_CODE as id,ACCT_HEAD_CODE||'-'||PAYER_NAME as text,PAYER_CURR_CODE as currencyCode,"
			+ " PAYER_EXG_RATE as ExchangeRate,Payer_address as payerAddress,port_code as pol,pod,payer_short_name as payerShortName    FROM "
			+ " (SELECT PA.ACCT_HEAD_CODE , PA.PAYER_NAME,PA.PAYER_CURR_CODE,PA.PAYER_EXG_RATE,Payer_address,s.port_code,s.pod,payer_short_name "
			+ " FROM PAYER_MASTER PA JOIN MLO_MASTER_DTL S ON S.PAYER_ID = PA.PAYER_CODE  AND S.MLO_CODE= ? and payer_active = 'Y' "
			+ " union    "
			+ " SELECT PA.ACCT_HEAD_CODE , PA.PAYER_NAME,PA.PAYER_CURR_CODE,PA.PAYER_EXG_RATE,Payer_address,'' as port_code,'' as pod,payer_short_name "
			+ " FROM safeen_payer_master PA ) temp";

	public static String getEInvoiceList = " SELECT gh.INVOICE_NO AS InvoiceNo, TO_CHAR(gh.Invoice_dt, 'DD-MM-YYYY') AS InvoiceDate, gh.submissionUid, gh.uuid,"
			+ " gh.prod_submissionUid prodsubmissionUid, gh.prod_uuid produuid, GET_COMPANY_NAME(gh.CUSTOMER) AS CustomerName, CASE WHEN gh.mlo LIKE 'P%' THEN pm.payer_name ELSE vm.vendor_name END AS MloName, gh.subject AS Subject, gh.currency AS CurrencyCode, gh.exchange_rate AS ExchangeRate, gh.tc_amount AS TotalTCamount, gh.bc_amount AS TotalBCamount, CASE WHEN gh.uuid IS NULL OR TRIM(gh.uuid) = '' THEN 'N' ELSE 'Y' END AS uuidcheck,CASE WHEN gh.e_inv_dt_submitted IS NOT NULL AND gh.e_inv_dt_submitted <= NOW() - INTERVAL '72 hours' THEN 'Y' ELSE 'N' END AS is72HoursPassed,status,"
			+ " CASE WHEN gh.prod_uuid IS NULL OR TRIM(gh.prod_uuid) = '' THEN 'N' ELSE 'Y' END AS produuidcheck,CASE WHEN gh.prod_e_inv_dt_submitted IS NOT NULL AND gh.prod_e_inv_dt_submitted <= NOW() - INTERVAL '72 hours' THEN 'Y' ELSE 'N' END AS is72HoursPassedProd,prod_status prodstatus,SUM(CASE WHEN gd.particulars NOT LIKE '2002%' THEN gd.tc_amount ELSE 0 END) AS taxableamount, SUM(CASE WHEN gd.particulars LIKE '2002%' THEN gd.tc_amount ELSE 0 END) AS taxamount,SUM(gd.tc_amount) AS totalPayableAmount "
			+ " FROM GENERALINVOICE_HDR gh LEFT JOIN generalinvoice_dtl gd ON gd.invoice_no = gh.invoice_no LEFT JOIN PAYER_MASTER pm ON pm.ACCT_HEAD_CODE = gh.MLO LEFT JOIN vendor_master vm ON vm.acct_head_code = gh.mlo WHERE gh.invoice_no LIKE '%MAGI25%' and  gh.CREATED_DT >= DATE '2025-07-01' "
			+ " GROUP BY gh.INVOICE_NO, gh.Invoice_dt, gh.submissionUid, gh.uuid, gh.prod_submissionUid, gh.prod_uuid, gh.CUSTOMER, gh.MLO, pm.payer_name, vm.vendor_name, gh.subject, gh.currency, gh.exchange_rate, gh.tc_amount,gh.e_inv_dt_submitted, gh.status, gh.prod_e_inv_dt_submitted, gh.prod_status ORDER BY gh.CREATED_DT DESC ";

	public static String getInvoiceHeaders= " SELECT invoice_no invoiceno, to_char(invoice_dt,'YYYY-MM-DD') invoicedate, CASE WHEN gh.mlo LIKE 'P%' THEN pm.payer_name ELSE vm.vendor_name END AS payer, "
			+ " LEFT(CASE WHEN gh.mlo LIKE 'P%' THEN pm.payer_address ELSE vm.vendor_address END, 50) AS payeraddress,"
			+ " COALESCE((SUBSTRING(CASE WHEN gh.mlo LIKE 'P%' THEN pm.payer_address ELSE vm.vendor_address END FROM 51 FOR 50)), '') AS payeraddress1, "
			+ " COALESCE((SUBSTRING(CASE WHEN gh.mlo LIKE 'P%' THEN pm.payer_address ELSE vm.vendor_address END FROM 101)), '') AS payeraddress2,"
			+ " CASE WHEN gh.mlo LIKE 'P%' THEN REPLACE(pm.payer_off_tel_num, ' ', '') ELSE REPLACE(vm.vendor_off_tel_num, ' ', '') END AS payerphno,"
			+ " CASE WHEN gh.mlo LIKE 'P%' THEN pm.payer_email ELSE vm.vendor_email END AS payeremail, "
			+ " CASE WHEN gh.mlo LIKE 'P%' THEN pm.tin ELSE vm.tin END AS payertin, "
			+ " 'NA' AS payersst,CASE WHEN gh.mlo LIKE 'P%' THEN pm.city_name ELSE vm.city_name END AS cityname,"
			+ " CASE WHEN gh.mlo LIKE 'P%' THEN pm.post_code ELSE vm.post_code END AS postcode,"
			+ " CASE WHEN gh.mlo LIKE 'P%' THEN pm.country_code ELSE vm.country_code END AS countrycode, "
			+ " CASE WHEN gh.mlo LIKE 'P%' THEN pm.state_code ELSE vm.state_code END AS statecode,"
			+ " CASE WHEN gh.mlo LIKE 'P%' THEN pm.idtype ELSE vm.idtype END AS idtype, "
			+ " CASE WHEN gh.mlo LIKE 'P%' THEN pm.idtypedesc ELSE vm.idtypedesc END AS idtypedesc,"
			+ " CASE WHEN gh.mlo LIKE 'P%' THEN pm.idtype ELSE vm.idtype END AS payerbrn, "
			+ " CASE WHEN gh.mlo LIKE 'P%' THEN pm.sst_number ELSE vm.sst_number END AS sstnumber "
			+ " FROM generalinvoice_hdr gh "
			+ " LEFT JOIN payer_master pm ON pm.acct_head_code = gh.mlo "
			+ " LEFT JOIN vendor_master vm ON vm.acct_head_code = gh.mlo "
			+ " WHERE invoice_no =? ";
	
	public static String getInvoiceDetails =" SELECT gd.invoice_no,ROUND(SUM(CASE WHEN gd.particulars NOT LIKE '2002%' THEN gd.tc_amount ELSE 0 END), 2) AS taxableamount, ROUND(SUM(CASE WHEN gd.particulars LIKE '2002%' THEN gd.tc_amount ELSE 0 END), 2) AS taxamount,ROUND(SUM(gd.tc_amount), 2) AS totalPayableAmount, STRING_AGG(CASE WHEN gd.particulars NOT LIKE '2002%' THEN ahm.acct_head_name || '-' || gd.description ELSE NULL END, '||') AS description,SUM(CASE WHEN gd.particulars NOT LIKE '2002%' THEN gd.vat_perc ELSE 0 END) AS vatperc FROM generalinvoice_dtl gd LEFT JOIN account_head_master ahm ON ahm.acct_head_code = gd.particulars WHERE gd.invoice_no = ? GROUP BY gd.invoice_no;" ;

	public static String insertLog ="insert into invoice_myr_submission_log_detail(invoice_no,payloadjson,finaljson,status,resp_description,service,created_dt) values(?,?,?,?,?,?,now())";

	public static String insertLog1 ="insert into invoice_myr_submission_log_detail(invoice_no,submissionUid,uuid,payloadjson,finaljson,status,resp_description,service,created_dt) values(?,?,?,?,?,?,?,?,now())";

	public static String updateGLInvoice ="update generalinvoice_hdr set submissionuid=?,uuid =?,e_inv_dt_submitted=now() where invoice_no =?";
	
	public static String updateGLInvoiceProd ="update generalinvoice_hdr set prod_submissionUid=?,prod_uuid =?,prod_e_inv_dt_submitted=now() where invoice_no =?";

	public static String insertException ="insert into invoice_myr_submission_log_detail(invoice_no,service,created_dt) values(?,?,now())";

	public static String insertErrorLog ="insert into invoice_myr_submission_log_detail(uuid,status,resp_description,error_code,description,service,created_dt) values(?,?,?,?,?,?,now())";

	public static String insertCancelLog ="insert into invoice_myr_submission_log_detail(uuid,status,resp_description,error_code,service,created_dt) values(?,?,?,?,?,now())";

	public static String updateGeneralInvoiceCancel ="update GENERALINVOICE_HDR set status=?,e_inv_dt_submitted=now() where uuid=?";
	
	public static String updateGeneralInvoiceInsert ="update GENERALINVOICE_HDR set status=?,e_inv_dt_submitted=now() where invoice_no=?";
	
    public static String updateGeneralInvoiceCancelProd ="update GENERALINVOICE_HDR set prod_status=?,prod_e_inv_dt_submitted=now() where prod_uuid=?";
	
	public static String updateGeneralInvoiceInsertProd ="update GENERALINVOICE_HDR set prod_status=?,prod_e_inv_dt_submitted=now() where invoice_no=?";

	public static String insertExceptionTIN ="insert into invoice_myr_submission_log_detail(invoice_no,resp_description,status,service,created_dt) values(?,?,?,?,now())";

	public static String getQrCodeList ="SELECT uuid AS uuid, submission_uid AS submissionUid, long_id AS longId, type_name AS typeName, type_version_name AS typeVersionName, issuer_tin AS issuerTin, issuer_name AS issuerName, receiver_id AS receiverId, receiver_name AS receiverName, date_time_received AS dateTimeReceived, date_time_validated AS dateTimeValidated, total_excluding_tax AS totalExcludingTax, total_discount AS totalDiscount, total_net_amount AS totalNetAmount, total_payable_amount AS totalPayableAmount, status AS status, created_by_user_id AS createdByUserId, document_status_reason AS documentStatusReason, cancel_date_time AS cancelDateTime, reject_request_date_time AS rejectRequestDateTime, invoice_no AS invoiceno, date_time_issued AS dateTimeIssued, validation_status AS validationStatus FROM E_INVOICE_SUBMISSION where uuid=? ";

	public static String insertExceptionDetails ="insert into invoice_myr_submission_log_detail(invoice_no,service,resp_description,created_dt) values(?,?,?,now())";
			

	
}
