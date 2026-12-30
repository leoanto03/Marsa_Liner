package com.feedertech.finance.invoice.purchaseinvoice;

public class PurchaseInvoiceQueryUtil {

	public static final String sGetSupplierList = "select ACCT_HEAD_CODE id, "
			+ "CASE WHEN VENDOR_SHORT_NAME IS NOT NULL THEN  acct_head_code||'-'||VENDOR_SHORT_NAME || '-' || VENDOR_NAME " + "ELSE acct_head_code||'-'||VENDOR_NAME END AS text, "
			+ "CASE WHEN vendor_type like '%A%' THEN 'Y' " + "ELSE 'N' END as isAgent from vendor_master where vendor_active='Y' ";

	public static final String GET_VOUCHERNO = "SELECT invoice_no AS puchaseInvoiceNo,invoice_no as id,invoice_no as text from PURCHASE_INVOICE_HDR  ";

	public static final String sGetPurchaseNo = "select purchase_order_no purchaseOrderNo,purchase_order_no as id,purchase_order_no as text "
			+ "from po_bunker_supplied where purchase_order_no Not in " + "(select Purchase_no from PURCHASE_INVOICE_HDR where purchase_no is  not null) "
			+ "UNION select LPO_NO as LPONo,LPO_NO as id,LPO_NO as text from LPO_HDR where LPO_NO Not in "
			+ "(select Purchase_no from PURCHASE_INVOICE_HDR where purchase_no is  not null)";

	public static final String sGetPurchaseNoEdit = "select purchase_order_no purchaseOrderNo,purchase_order_no id,purchase_order_no as text from po_bunker_supplied ";

	public static String sCompanyDropDown = "select company_code as id,company_code|| '-' || company_name as text,location as company from company_master where company_code='C0001'";

	public static String GET_PURCHASE_INVOICE_HDR = "select invoice_no puchaseInvoiceNo,to_char(invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate, "
			+ " purchase_no purchaseOrderNo,to_char(due_dt,'dd/mm/yyyy') dueDate,partyinvoice_no partyInvoiceNo, "
			+ " to_char(partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,currency currency, " + " exchange_rate exgRate,description description,supplier supplier, "
			+ " BC_AMOUNT bcAmount,TC_AMOUNT tcAmount, " + " company_code company,JV_NO as jvNo, msa_flag as msaFlag,trade_flag as tradeflag,local_amt_aed as localAmount from PURCHASE_INVOICE_HDR where invoice_no=?";

	public static String GET_PURCHASE_INVOICE_HDR_TEMP ="select invoice_no purchaseDraftNo,draft_mode as draftMode ,to_char(invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate, "
			+ " purchase_no purchaseOrderNo,to_char(due_dt,'dd/mm/yyyy') dueDate,case when not null_or_empty(partyinvoice_no) then partyinvoice_no else purchase_inv_no end as partyInvoiceNo, "
			+ " to_char(partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,currency currency, " + " exchange_rate exgRate,description description,supplier supplier, "
			+ " BC_AMOUNT bcAmount,TC_AMOUNT tcAmount, " + " d.company_code company,JV_NO as jvNo,case when null_or_empty(claim_id)=false then 'YES' else 'NO' end as claimid, coalesce(claim_id,0::text) as agentCorrectionId, msa_flag as msaFlag,trade_flag as tradeflag from purchase_invoice_hdr_temp d left join po_surveyor_supplied po on po.purchase_ref_no = d.purchase_no  where invoice_no=?";

	public static String GET_PURCHASE_INVOICE_DTL = " select ACT_NAME as accountHeadCode,SHT_DETAILS as shortDetail,CURRENCY as currency, "
			+ "  EXCHANGE_RATE as exchangeRate,BC_AMOUNT as bcAmount ,TC_AMOUNT as tcAmount, "
			+ " VESSEL as vesselCode,VOYAGE as voyageCode ,SECTOR as sectorCode,SUBGROUP_CODE as subGrpCode ,SL_NO as siNo , "
			+ " SUB_ACCOUNT_CODE as subAccountCode,EMPLOYEE as employeeCode,case when null_or_empty(PORT_SEQUENCE)=false then PORT_SEQUENCE||'-'||PORT else PORT end as portCode,AGENT as agentCode,LOCATION as countryCode, "
			+ " CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ " QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,DEPARTMENT as departmentCode,to_char(from_date,'dd/mm/yyyy') fromDate,"
			+ "to_char(to_date,'dd/mm/yyyy') toDate " + "  ,jvtype as jvType, (select JV_TYPE_NAME from JV_TYPE_MASTER where JV_TYPE_CODE = jvtype) as jvTypeName,local_amt_aed as localAmt from PURCHASE_INVOICE_DTL where PURCHASE_INV_NO= ? order by SL_NO ";

	/*public static String GET_PURCHASE_INVOICE_DTL_TEMP = " select ACT_NAME as accountHeadCode,SHT_DETAILS as shortDetail,CURRENCY as currency, "
			+ "  EXCHANGE_RATE as exchangeRate,BC_AMOUNT as bcAmount ,TC_AMOUNT as tcAmount, "
			+ " VESSEL as vesselCode,VOYAGE as voyageCode ,SECTOR as sectorCode,SUBGROUP_CODE as subGrpCode ,SL_NO as siNo , "
			+ " sub_account_code as subAccountCode,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode, "
			+ " CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ " QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,DEPARTMENT as departmentCode,to_char(from_date,'dd/mm/yyyy') fromDate,"
			+ "to_char(to_date,'dd/mm/yyyy') toDate,coalesce(vat_percent,'0.0')::numeric as vatTaxPercent, coalesce(vat_ex_rate,'0.0')::numeric as vatTaxExcRate, coalesce(vat_amount,'0.0')::numeric as vatTaxAmount, coalesce(vat_bc_amount,'0.0')::numeric as vatTaxBcAmount "
			+ " FROM PURCHASE_INVOICE_DTL_TEMP where PURCHASE_INV_NO= ? and  ACT_NAME not in ('10090022','10090023','10090027') order by SL_NO ";*/
	
	public static String GET_PURCHASE_INVOICE_DTL_TEMP = "select ACT_NAME as accountHeadCode,SHT_DETAILS as shortDetail,pindtl.CURRENCY as currency, "
			+ "pindtl.EXCHANGE_RATE as exchangeRate,pindtl.BC_AMOUNT as bcAmount ,pindtl.TC_AMOUNT as tcAmount, "
			+ "COALESCE(pindtl.VESSEL, ac.vessel) as vesselCode,COALESCE(pindtl.VOYAGE,ac.voyage) as voyageCode ,SECTOR as sectorCode,SUBGROUP_CODE as subGrpCode ,SL_NO as siNo , "
			+ "pindtl.sub_account_code as subAccountCode,EMPLOYEE as employeeCode,case when null_or_empty(PORT_SEQUENCE)=false then PORT_SEQUENCE||'-'||PORT else PORT end as portCode,pindtl.AGENT as agentCode,LOCATION as countryCode, "
			+ "CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,pindtl.DEPARTMENT as departmentCode,to_date(from_date,'dd/mm/yyyy')::varchar fromDate, "
			+ "to_date(to_date,'dd/mm/yyyy')::varchar toDate,coalesce(vat_percent,'0.0')::numeric as vatTaxPercent, coalesce(vat_ex_rate,'0.0')::numeric as vatTaxExcRate, coalesce(vat_amount,'0.0')::numeric as vatTaxAmount, coalesce(vat_bc_amount,'0.0')::numeric as vatTaxBcAmount "
			+ " ,jvtype as jvType from PURCHASE_INVOICE_DTL_TEMP pindtl left join agent_correction ac on ac.agent_claim_id=pindtl.sht_details where PURCHASE_INV_NO= ? and  ACT_NAME not in ('10090022','10090023','10090027') order by SL_NO";

	public static String sUpdatePurchaseInvoice = " UPDATE PURCHASE_INVOICE_HDR_TEMP SET INVOICE_DT = to_date(? ,'dd-mm-yyyy'),PURCHASE_NO=?,SUPPLIER=?, "
			+ " DUE_DT=to_date(? ,'dd-mm-yyyy'),CURRENCY=?,EXCHANGE_RATE=?,DESCRIPTION=?,BC_AMOUNT=?, "
			+ " TC_AMOUNT=?,PARTYINVOICE_NO=?,PARTYINVOICE_DT=to_date(? ,'dd-mm-yyyy'),MODIFIED_BY=?, " + " MODIFIED_DT=now(),COMPANY_CODE=?,MSA_FLAG=?,local_amt_aed=? WHERE INVOICE_NO=?";
	
	public static String PENDING_SECOND_LEVEL_CLAIM = "update agent_correction set status='Pending', level2_approval='Pending',approved_status ='P',apprej_level2_remarks=null,  apprej_level2_created_date=null,  apprej_level2_created_by=null  where agent_claim_id=(select claim_id from purchase_invoice_hdr_temp where invoice_no=?)";

	public static String GET_CURRENCY_LIST = " select CURRENCY_CODE as id,CURRENCY_CODE || '-' || CURRENCY_NAME as text from currency_master ";

	public static String UPDATE_JVNO_PURCHASE_INV_HDR = " UPDATE PURCHASE_INVOICE_HDR SET JV_NO = ? WHERE INVOICE_NO=? ";

	// public static String GET_REF_NO_FEEDER =
	// "select replace( 'FPIN16' || to_char( nvl(max(substr(REF_NO,7,5)),0) +1,'00000'),' ','') from PURCHASE_INVOICE_HDR where substr(REF_NO,0,6) like 'FPIN16%'";
	public static String GET_REF_NO_FEEDER = "select replace( 'MPIN18' || to_char( COALESCE(max(substr(REF_NO,7,5)):: int ,0) +1,'00000'),' ','') from PURCHASE_INVOICE_HDR where REF_NO like 'MPIN18%'";

	// public static String GET_REF_NO_OWNERS =
	// "select replace( 'OPIN16' || to_char( nvl(max(substr(REF_NO,7,5)),0) +1,'00000'),' ','') from PURCHASE_INVOICE_HDR where substr(REF_NO,0,6) like 'OPIN16%'";

	public static String GET_REF_NO_OWNERS = "select replace( 'OPIN18' || to_char( COALESCE(max(substr(REF_NO,7,5))::int,0) +1,'00000'),' ','') from PURCHASE_INVOICE_HDR where REF_NO like 'OPIN18%'";

	public static String GET_COMPANY_CODE = "select COMPANY_CODE from COMPANY_MASTER where SHORT_NAME=?";

	public static String GET_SUPPLIER_CODE = "select ACCT_HEAD_CODE from VENDOR_MASTER WHERE VENDOR_NAME=?";

	public static String GET_ACCOUNT_CODE = " select ACCT_HEAD_CODE from ACCOUNT_HEAD_MASTER WHERE ACCT_HEAD_NAME =? ";

	public static final String sGetSupplierCurrRate = "select VENDOR_CURR_CODE currency,COALESCE(vendor_exg_rate,1.0) exgRate,currency_default currDefault, "
			+ "currency_conver_from fromCurr, currency_conver_to toCur,Currency_fraction currFraction, "
			+ "CASE WHEN vendor_type like '%A%' THEN 'Y' ELSE 'N' END as isAgent from vendor_master, "
			+ "Currency_master where currency_code = VENDOR_CURR_CODE and ACCT_HEAD_CODE=?";
	
	public static final String sGetSupplierCurrRateAgentCorrection = "select VENDOR_CURR_CODE currency,COALESCE(vendor_exg_rate,1.0) exgRate,currency_default currDefault, "
			+ "currency_conver_from fromCurr, currency_conver_to toCur,Currency_fraction currFraction, "
			+ "CASE WHEN vendor_type like '%A%' THEN 'Y' ELSE 'N' END as isAgent from vendor_master, "
			+ "Currency_master where currency_code = VENDOR_CURR_CODE and vendor_code=?";

	public static final String sGetPurchaseCurrRate = "select c.currency_code currency,b.exchange_rate exgRate,c.currency_conver_from fromCurr,c.currency_conver_to toCur,Currency_fraction currFraction from PO_BUNKER_SUPPLIED a, vbusiness_associate b, Currency_master c where b.company_code=a.SUPPLIER_ID and c.currency_code = b.currency and a.purchase_order_no =?";

	public static final String sGetVoyageList = "SELECT VOYAGE_ID id,VOYAGE_ID text,VOYAGE_ID voyageCode,VESSEL_ID vesselCode,SECTOR_ID sectorCode FROM VOYAGE order by voyage_id";

	public static final String subGroupType = "select distinct type from SUB_GROUP_ACCT_MASTER";

	public static final String newSubGroupB = "select sub_group_acct_code,sub_group_acct_name from SUB_GROUP_ACCT_MASTER where type = ? and sub_group_acct_code not in 'A0301' ";

	public static final String subGroupBuisness = "select distinct Acct_head_code subGroupAccountCode,company_name companyName,currency currency, exchange_rate exchangeRate, currency_conver_from fromCurr,currency_conver_to toCur, Currency_fraction currFraction from vbusiness_associate, currency_master where currency=currency_code";

	public static final String sGetVesselList = "select Vessel_code id,vessel_name text,Vessel_code vesselCode,vessel_name vesselName from vessel_master order by vessel_name ASC";

	public static final String sGetSectorList = "select sector_code id,sector_name text,sector_code sectorCode,sector_name sectorName from SECTOR_MASTER order by sector_name";

	public static final String sAddPurchaseInvoice = "INSERT INTO PURCHASE_INVOICE_HDR (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ " CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,REF_NO,MSA_FLAG,trade_flag,local_amt_aed)  "
			+ " VALUES(?,to_date(?,'dd-mm-yy'),COALESCE(?,'-'), ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?,?,?,?,?)";

	public static final String sAddPurchaseInvoice_draft = "INSERT INTO PURCHASE_INVOICE_HDR_TEMP (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ " CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,REF_NO,DRAFT_MODE,approve_status,msa_flag,trade_flag,local_amt_aed)  "
			+ " VALUES(?,to_date(?,'dd-mm-yy'),COALESCE(?,'-'), ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?,?,?,'N',?,?,?)";

	public static final String sAddDanaosPurchaseInvoice = "INSERT INTO PURCHASE_INVOICE_HDR (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ " CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,is_danaos,danaos_invoice_no,REF_NO)  "
			+ " VALUES(?,to_date(?,'dd-mm-yy'),?, ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?,?,?,?)";

	public static final String sAddPurchaseInvoiceDetail = "INSERT INTO PURCHASE_INVOICE_DTL (PURCHASE_INV_NO, ACT_NAME,SHT_DETAILS, EXCHANGE_RATE," + " CURRENCY, AMOUNT_LC,"
			+ " TC_AMOUNT,VESSEL,VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO) VALUES(" + " 'PIN000SAM1',:acctName, :shortDetail,:exgRate,:currency,"
			+ " :amount,:amountUsd,:vesselCode,:voyageCode,:service,'A0101',1)";

	public static final String sGetSubGroupAccountList = "SELECT SUB_GROUP_ACCT_CODE id, SUB_GROUP_ACCT_NAME as text FROM SUB_GROUP_ACCT_MASTER ORDER BY SUB_GROUP_ACCT_NAME asc";

//	public static final String sGetSubGridAcctDtlDrpDwn = "SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and  acct_head_code not in('20020023','20020024','20020025','20020026','20020028') and acct_head_code not like '4%' ORDER BY  acct_head_code asc";
	
	public static final String sGetSubGridAcctDtlDrpDwn = " with a as (SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for from ACCOUNT_HEAD_MASTER " 
			+ " where acct_head_status = 'Y' and  acct_head_code not in ('20020023','20020024','20020025','20020026','20020028') and acct_head_code not like '4%') "
			+ " ,b as (SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for from ACCOUNT_HEAD_MASTER " 
			+ " where acct_head_status = 'Y' and  acct_head_code in ('40040002')) select * from a union select * from b order by accountHeadCode asc ";

	public static final String sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI_SIN = "SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for  from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and  acct_head_code not in('20020023','20020024','20020025','20020026','20020028')  and acct_head_for='A' and acct_head_code not like '4%' ORDER BY  acct_head_code asc";

	public static final String sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI = "SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for  from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and  acct_head_code not in('20020023','20020024','20020025','20020026','20020028') ORDER BY  acct_head_code asc";

	public static final String  sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI_Extra= " with a as( " + 
			"        SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for  " + 
			"        from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' " + 
			"        and  acct_head_code not in('20020023','20020024','20020025','20020026','20020028')  and acct_head_for='A' and acct_head_code not like '4%' " + 
			"   union " + 
			"        SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for " + 
			"        from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and  acct_head_code  in('50010002','50010005','40040002') " + 
			") " + 
			"select * from a ORDER BY  accountHeadCode asc ";

	public static final String  sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI_Extra_New= " with a as( " + 
			"        SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for  " + 
			"        from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' " + 
			"        and  acct_head_code not in('20020023','20020024','20020025','20020026','20020028')  and acct_head_for='A' and acct_head_code not like '4%' " + 
			"   union " + 
			"        SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for " + 
			"        from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and (acct_head_code  in('50010002','50010005') or acct_head_for='P' ) and acct_head_code not like '4%' " +
			" union " +
			" SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for  " +
			" from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and (acct_head_code  in('40040002')) " +
			") " + 
			"select * from a ORDER BY  accountHeadCode asc ";
	
	public static final String sGetSubGridAcctDtlDrpDwnBR = "SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and acct_head_code not in('10090023','10090024','10090025','10090027','10090028')  ORDER BY  acct_head_code asc";

	public static final String sGetSubGridAcctDtlDrpDwn_bp = "SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and acct_head_code != '10080001' and  acct_head_code not in('20020024','20020025','20020026','20020028') ORDER BY  acct_head_code asc";

	public static final String sGetSubGrpAcctDtlDrpDwn = "SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate from ACCOUNT_HEAD_MASTER  where subgroup_acct_code = ? ORDER BY  acct_head_name asc";

	/*public static final String sGetPurchaseInvoiceHdrList_2017 = " with filecount as ( " + 
			"  select quotation_no,count(*) filecount from quotation_files where quotation_no  in (select invoice_no from purchase_invoice_hdr  where   created_dt::date >= current_date - interval '2' year) group by quotation_no " + 
			"  ) " + 
			"select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,to_char(d.created_dt,'dd/mm/yyyy') puchaseCreatedDate,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, " + 
			"to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView, " + 
			" COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT " + 
			" tcAmount,d.company_code company ,(select invoice_no from purchase_invoice_hdr where actual_pin_no = d.invoice_no limit 1 ) as reversedFor,emp_name createdBy,is_verified isVerified " + 
			"  ,case when coalesce(filecount,0) >0 then true else false end as fileexist, case when null_or_empty(claim_id)=false then 'YES' else 'NO' end as claimid, coalesce(claim_id,0::text) as agentCorrectionId  " + 
			"from PURCHASE_INVOICE_HDR d left join " + 
			" vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier   left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code  " + 
			" left join employee_master emp on emp.emp_id = d.created_by  " + 
			" left join filecount on quotation_no=d.invoice_no " + 
			"where form_code =? and user_id = ? and  to_char(d.invoice_dt::date,'YYYY') >=extract('Year' from current_date)::varchar  " + 
			"order by d.invoice_dt::date desc,d.invoice_no desc, d.invoice_dt desc";*/
	
	public static final String sGetPurchaseInvoiceHdrList_2017 ="select * from get_purchase_invoice_list_last_one_yr(?,?)";
			
			/*" select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,"
			+ "to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView,"
			+ " COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT"
			+ " tcAmount,d.company_code company ,"
			+ "(select invoice_no from purchase_invoice_hdr where actual_pin_no = d.invoice_no limit 1 ) as reversedFor,emp_name createdBy,is_verified isVerified"
			+ "  ,(select case when (select count(*) from quotation_files where quotation_no=d.invoice_no )>0 then true else false end) as fileexist "
			+ "from PURCHASE_INVOICE_HDR d left join"
			+ " vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier   left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code "
			+ " left join employee_master emp on emp.emp_id = d.created_by "
			+ "where form_code = ? and user_id = ? and d.invoice_no SIMILAR TO '(MPIN18|MPINSH18|MPIN19|MPINSH19|GSIPIN18|GSIPIN19|GMAPIN18|GMAPIN19|MPIN20|MPINSH20|GSIPIN20|GMAPIN20|MPIN21|MPINSH21|GSIPIN21|GMAPIN21)%' order by puchaseInvoiceNo desc";*/

	public static final String sGetPurchaseInvoiceHdrList = " select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,to_char(d.created_dt,'dd/mm/yyyy') puchaseCreatedDate,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,"
			+ "to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView,"
			+ " COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT"
			+ " tcAmount,d.company_code company ,"
			+ "(select invoice_no from purchase_invoice_hdr where actual_pin_no = d.invoice_no limit 1 ) as reversedFor,emp_name createdBy,is_verified isVerified "
			+ "from PURCHASE_INVOICE_HDR d left join"
			+ " vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier   left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code "
			+ " left join employee_master emp on emp.emp_id = d.created_by " + "where form_code = ? and user_id = ? order by d.created_dt desc";

	/*public static final String sGetPurchaseInvoiceHdrListAll = " with filecount as (  " + 
			"  select quotation_no,count(*) filecount from quotation_files where quotation_no  in (select invoice_no from purchase_invoice_hdr ) group by quotation_no  " + 
			"  )  " + 
			"select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,to_char(d.created_dt,'dd/mm/yyyy') puchaseCreatedDate,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,  " + 
			"to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView,  " + 
			" COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT  " + 
			" tcAmount,d.company_code company ,  " + 
			"(select invoice_no from purchase_invoice_hdr where actual_pin_no = d.invoice_no limit 1 ) as reversedFor,emp_name createdBy,is_verified isVerified    " + 
			" ,case when coalesce(filecount,0) >0 then true else false end as fileexist, case when null_or_empty(claim_id)=false then 'YES' else 'NO' end as claimid, coalesce(claim_id,0::text) as agentCorrectionId   " + 
			"from PURCHASE_INVOICE_HDR d left join  " + 
			" vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier  left join filecount on quotation_no=d.invoice_no  " + 
			" left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code   " + 
			" left join employee_master emp on emp.emp_id = d.created_by    where form_code = ? and user_id = ?  order by d.created_dt desc ";*/
	
	public static final String sGetPurchaseInvoiceHdrListAll ="select * from get_purchase_invoice_list_all(?,?)";
			
			/*" select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,"
			+ "to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView,"
			+ " COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT"
			+ " tcAmount,d.company_code company ,"
			+ "(select invoice_no from purchase_invoice_hdr where actual_pin_no = d.invoice_no limit 1 ) as reversedFor,emp_name createdBy,is_verified isVerified "
			+ "from PURCHASE_INVOICE_HDR d left join"
			+ " vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier   left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code "
			+ " left join employee_master emp on emp.emp_id = d.created_by " + "where form_code = ? and user_id = ?  order by puchaseInvoiceNo desc";*/

	public static final String sGetPurchaseInvoiceHdrList_date = " select d.invoice_no puchaseInvoiceNo,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,to_char(d.created_dt,'dd/mm/yyyy') puchaseCreatedDate,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,"
			+ "to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView,"
			+ " COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT"
			+ " tcAmount,d.company_code company ,"
			+ "(select invoice_no from purchase_invoice_hdr where actual_pin_no = d.invoice_no limit 1 ) as reversedFor,emp_name createdBy,is_verified isVerified,CASE WHEN null_or_empty(d.approved_by)=true then  COALESCE(get_empname(d.verified_by),'') else   COALESCE(get_empname(d.approved_by),'') end as approvedby,case when null_or_empty(po.payment_order_no)=false then po.payment_order_no else '' end as payment_order_no "
			+ "from PURCHASE_INVOICE_HDR d left join payment_order po on po.pur_inv_no = d.invoice_no left join"
			+ " vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier   left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code "
			+ " left join employee_master emp on emp.emp_id = d.created_by " + "where form_code = 'F0186' and user_id = ?" ;

//	public static final String sGetPurchaseInvoiceHdrList_draft = "select * from (select po.voyage_id as voyageName,po.purchase_inv_no as puchaseInvoiceNo,d.invoice_no purchaseDraftNo, d.draft_mode as draftMode ,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo," + 
//			"to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate," + 
//			"d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier,coalesce(GET_EMPNAME(d.created_by),'')  as createdName,to_char(d.created_dt,'dd/mm/yyyy') createdDt, ur.is_delete urIsDelete, ur.is_modify urIsEdit," + 
//			"ur.is_print urIsPrint, ur.is_view urIsView,COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount," + 
//			"d.company_code company ,coalesce(d.approve_status,'N') as approveStatus,d.created_by as createdBy,d.created_dt from PURCHASE_INVOICE_HDR_TEMP d  " + 
//			" left join  vendor_master vm on vm.acct_head_code = d.supplier" + 
//			" left join mlo_master mlo on mlo.mlo_code=d.supplier " + 
//			" left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code   " + 
//			" left join po_surveyor_supplied po on po.purchase_ref_no = d.purchase_no  "
//			+ " where coalesce(d.approve_status,'N')='N' and  form_code = ? and user_id = ? )t order by created_dt desc" ; .
	
	public static final String sGetPurchaseInvoiceHdrList_draft = "with filecount as (select quotation_no,count(*) filecount from quotation_files where quotation_no in(select invoice_no from purchase_invoice_hdr_temp)group by quotation_no)"
			+ "select * from (select po.voyage_id as voyageName,po.purchase_inv_no as puchaseInvoiceNo,d.invoice_no purchaseDraftNo, d.draft_mode as draftMode ,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo, "
			+ "to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate, "
			+ "d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier,coalesce(GET_EMPNAME(d.created_by),'')  as createdName,to_char(d.created_dt,'dd/mm/yyyy') createdDt, ur.is_delete urIsDelete, ur.is_modify urIsEdit, "
			+ "ur.is_print urIsPrint, ur.is_view urIsView,COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount, "
			+ "d.company_code company ,coalesce(d.approve_status,'N') as approveStatus,d.created_by as createdBy,d.created_dt,"
			+ "case when coalesce(filecount,0) >0 then true else false end as fileexist, (select count(*) from quotation_files f where f.quotation_no=d.invoice_no) as filecount, case when null_or_empty(d.claim_id)=false then 'YES' else 'NO' end as claimid, coalesce(d.claim_id,0::text) as agentCorrectionId from PURCHASE_INVOICE_HDR_TEMP d   "
			+ "left join vendor_master vm on vm.acct_head_code = d.supplier " + "left join mlo_master mlo on mlo.mlo_code=d.supplier  "
			+ "left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code    " + "left join po_surveyor_supplied po on po.purchase_ref_no = d.purchase_no "
			+ "left join filecount on quotation_no=d.invoice_no " + "where coalesce(d.approve_status,'N')='N' and  form_code = ? and user_id = ?)t order by created_dt desc";
		

	public static String GET_DRAFT_NUMBER ="  SELECT CASE WHEN MAX(invoice_no) IS NULL THEN 'DPI00001' " + 
			" ELSE rpad(MAX(invoice_no),3,'DPI')|| lpad(cast(MAX(cast((SUBSTRING(invoice_no,4)) as int))+1 as text),5,'0') END FROM purchase_invoice_hdr_temp " ;
	
	public static String GET_DRAFT_NUMBER_new ="  SELECT CASE WHEN MAX(invoice_no) IS NULL THEN ? " + 
			" ELSE rpad(MAX(invoice_no),3,?)|| lpad(cast(MAX(cast((SUBSTRING(invoice_no,4)) as int))+1 as text),5,'0') END FROM purchase_invoice_hdr_temp  where INVOICE_NO like ? " ;
	
	public static String GET_DRAFT_NUMBER_OTHERS ="  SELECT CASE WHEN MAX(invoice_no) IS NULL THEN ? " + 
			" ELSE rpad(MAX(invoice_no),5,?)|| lpad(cast(MAX(cast((SUBSTRING(invoice_no,6)) as int))+1 as text),5,'0') END FROM purchase_invoice_hdr_temp  where INVOICE_NO like ? " ;
	 
	
 			/* " SELECT CASE WHEN MAX(invoice_no) IS NULL  THEN 'DPI00001'"
			+ "  ELSE  rpad(MAX(invoice_no),3,'DPI')|| lpad(cast(cast((SUBSTRING(MAX(invoice_no),4)) as int)+1" + "  as text),3,'0') END FROM purchase_invoice_hdr_temp";*/
	public static final String deletePurchaseInvoiceDtl = "delete from PURCHASE_INVOICE_DTL_TEMP where purchasE_inv_no=?";
	public static final String deletePurInvDueDateDtl = "delete from PURCHASE_INV_DUE_DATE_TEMP where purchase_inv_no=?";
	public static final String deletePurchaseInvoiceHdr = "delete from PURCHASE_INVOICE_HDR_TEMP where invoice_no=?";

	public static final String sGetPurchaseInvoiceDtlList = "select ACT_NAME,SHT_DETAILS,CURRENCY,EXCHANGE_RATE,BC_AMOUNT,TC_AMOUNT,VESSEL,VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE from PURCHASE_INVOICE_DTL where PURCHASE_INV_NO=?";

	public static final String SAVE_PURCHASE_INVOICE_DTL = " INSERT INTO PURCHASE_INVOICE_DTL(PURCHASE_INV_NO,ACT_NAME,SHT_DETAILS,CURRENCY,EXCHANGE_RATE,BC_AMOUNT ,TC_AMOUNT,DEPARTMENT,VESSEL, "
			+ " VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE ,PORT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER, "
			+ " QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE,FROM_DATE,TO_DATE,JVTYPE,local_amt_aed) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(? ,'dd-mm-yyyy'),to_date(? ,'dd-mm-yyyy'),?,?)";

	public static final String SAVE_PURCHASE_INVOICE_DTL_VAT = " INSERT INTO PURCHASE_INVOICE_DTL(PURCHASE_INV_NO,ACT_NAME,SHT_DETAILS,CURRENCY,EXCHANGE_RATE,BC_AMOUNT ,TC_AMOUNT,DEPARTMENT,VESSEL, "
			+ " VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE ,PORT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER, "
			+ " QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE,FROM_DATE,TO_DATE,vat_percent,vat_ex_rate,vat_amount,vat_bc_amount, JVTYPE,local_amt_aed) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?::timestamp,?::timestamp,?,?,?,?,?,?)";

	public static final String SAVE_PURCHASE_INVOICE_DTL_VAT_TEMP = " INSERT INTO PURCHASE_INVOICE_DTL_TEMP(PURCHASE_INV_NO,ACT_NAME,SHT_DETAILS,CURRENCY,EXCHANGE_RATE,BC_AMOUNT ,TC_AMOUNT,DEPARTMENT,VESSEL, "
			+ " VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE ,PORT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER, "
			+ " QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE,FROM_DATE,TO_DATE,vat_percent,vat_ex_rate,vat_amount,vat_bc_amount, JVTYPE) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(? ,'dd-mm-yyyy'),to_date(? ,'dd-mm-yyyy'),?,?,?,?,?)";

	public static final String SAVE_PURCHASE_INVOICE_DTL_TEMP = " INSERT INTO purchase_invoice_dtl_temp(PURCHASE_INV_NO,ACT_NAME,SHT_DETAILS,CURRENCY,EXCHANGE_RATE,BC_AMOUNT ,TC_AMOUNT,DEPARTMENT,VESSEL, "
			+ " VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE ,PORT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER, "
			+ " QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE,FROM_DATE,TO_DATE,VAT_PERCENT,VAT_EX_RATE,VAT_AMOUNT,VAT_BC_AMOUNT, JVTYPE,local_amt_aed) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(? ,'dd-mm-yyyy'),to_date(? ,'dd-mm-yyyy'),?,?,?,?,?,?)";

	public static final String sGetSubAcctList = "select * from ((select mlo_code as id,mlo_name as text from MLO_MASTER limit 100) "
			+ "union (select vendor_code as id,vendor_name as text from VENDOR_MASTER limit 100)) as t1 " + "order by text asc";

	public static final String getYear = " select to_char(current_date,'yyyy') as year";
	public static final String GENERATE_PURCHASE_INVOICE_NO = " SELECT CASE WHEN MAX(INVOICE_NO) IS NULL THEN ? ||'00001' ELSE rpad(MAX(INVOICE_NO),8,?)|| lpad((null_or_empty(MAX(SUBSTRING(INVOICE_NO,9)::int)::text,'0')::int+1)::text,4,'0') END AS INVOICE_NO FROM purchase_invoice_hdr where INVOICE_NO like ? ";

	public static final String GENERATE_PURCHASE_INVOICE_NO_SIN_MALAYSIA = "SELECT CASE WHEN MAX(INVOICE_NO) IS NULL THEN ? ||'00001' ELSE rpad(MAX(INVOICE_NO),9,?)|| "
			+ "lpad(cast(cast((null_or_empty(SUBSTRING(MAX(INVOICE_NO),9),'0')) as int)+1 as text),3,'0') END AS INVOICE_NO "
			+ "FROM purchase_invoice_hdr where INVOICE_NO like ?";

	public static final String GENERATE_PURCHASE_INVOICE_NO_DUBAI = "SELECT CASE WHEN MAX(INVOICE_NO) IS NULL THEN ?||'00001' ELSE rpad(MAX(INVOICE_NO),6,?)|| "
			+ "lpad(cast(cast((null_or_empty(SUBSTRING(MAX(INVOICE_NO),7),'0')) as int)+1 as text),5,'0') END AS INVOICE_NO "
			+ "FROM purchase_invoice_hdr where INVOICE_NO like ? ";

	public static final String sGeneratePurchaseInvoiceNo = "select ? || nvl(lpad(to_char(max(to_number(substr(INVOICE_NO,?)))+1), "
			+ "decode(length(to_char(max(to_number(substr(INVOICE_NO,?)))+1)),1,5,2,5,3,5,4,5,5,5, "
			+ "length(to_char(max(to_number(substr(INVOICE_NO,?)))+1))),'0'),'00001') as PIN_NO " + "from purchase_invoice_hdr where INVOICE_NO like ?";

	public static final String sGetRelatedPartyCurrRate = "select MLO_CURR_CODE as currencyCode,MLO_EXG_RATE as exchangeRate from MLO_MASTER WHERE MLO_CODE=?";

	public static final String GET_PURCHASE_INVOICE_HDR_VIEW = ""
			+ "select pinhdr.invoice_no puchaseInvoiceNo,to_char(pinhdr.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate, "
			+ "						pinhdr.purchase_no purchaseOrderNo,to_char(pinhdr.due_dt,'dd/mm/yyyy') dueDate,pinhdr.partyinvoice_no partyInvoiceNo, "
			+ "						to_char(pinhdr.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,pinhdr.currency currency, "
			+ "						(select Pinhdr.invoice_no from purchase_invoice_hdr where actual_pin_no = pinhdr.invoice_no limit 1 ) as reversedFor , "
			+ "						pinhdr.exchange_rate as exchangeRate,pinhdr.description description,pinhdr.supplier supplierCode,pinhdr.supplier||'-'||supp.Vendor_Name as supplierName, "
			+ "						pinhdr.BC_AMOUNT as totalBCamount,pinhdr.TC_AMOUNT as totalTCamount, Pinhdr.company_code companyCode,Pinhdr.company_code||'-'||comp.company_name companyName, "
			+ "						Comp.Address companyAddress, Comp.Location as companyLocation, "
			+ "						Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency,pinhdr.JV_NO as jvNo, pinhdr.REF_NO refNo, "
			+ "						get_empname(pinhdr.created_by) createdBy,case when null_or_empty(pinhdr.verified_by)=true then get_empname(pinhdr.approved_by) else get_empname(pinhdr.verified_by) end as approvedBy, case when null_or_empty(pinhdr.claim_id)=false then 'YES' else 'NO' end as claimid, coalesce(pinhdr.claim_id,0::text) as agentCorrectionId, pinhdr.msa_flag as msaFlag,pinhdr.trade_flag as tradeflag,coalesce(to_char(phd.created_dt,'dd/mm/yyyy'),to_char(pinhdr.created_dt,'dd/mm/yyyy')) as createdt,coalesce(to_char(pinhdr.approved_date,'dd/mm/yyyy'),to_char(pinhdr.created_dt,'dd/mm/yyyy')) as posteddate "
			+ "						,coalesce(pinhdr.local_amt_aed,0) as localAmount  from PURCHASE_INVOICE_HDR pinhdr "
			+ "						left join  purchase_invoice_hdr_temp phd on phd.original_pin=pinhdr.invoice_no "
			+ "						LEFT JOIN VENDOR_MASTER supp on Supp.ACCT_HEAD_CODE = Pinhdr.Supplier "
			+ "						LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = Pinhdr.COMPANY_CODE "
			+ "						where Pinhdr.invoice_no=?";


	
	public static final String GET_PURCHASE_INVOICE_HDR_PENDING_VIEW =	"select pinhdr.invoice_no puchaseInvoiceNo,to_char(invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate, "
			+ " purchase_no purchaseOrderNo,to_char(due_dt,'dd/mm/yyyy') dueDate,partyinvoice_no partyInvoiceNo, "
			+ " to_char(partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,pinhdr.currency currency, "
			+ " (select invoice_no from purchase_invoice_hdr where actual_pin_no = pinhdr.invoice_no limit 1 ) as reversedFor ,"
			+ " pinhdr.exchange_rate as exchangeRate,pinhdr.description description,pinhdr.supplier supplierCode, supp.Vendor_Name as supplierName, "
			+ " pinhdr.BC_AMOUNT as totalBCamount,pinhdr.TC_AMOUNT as totalTCamount, Pinhdr.company_code companyCode,comp.company_name companyName,  "
			+ " Comp.Address companyAddress, Comp.Location as companyLocation, "
				+ " Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency,JV_NO as jvNo, "
			+ " REF_NO refNo,get_empname(pinhdr.created_by) createdBy,pinhdr.created_by as createdCode,  case when null_or_empty(pinhdr.claim_id)=false then 'YES' else 'NO' end as claimid, coalesce(pinhdr.claim_id,0::text) as agentCorrectionId, case when null_or_empty(QF.FILE_PATH)=false then 'YES' else 'NO' end as countcheck, pinhdr.msa_flag as msaFlag,pinhdr.trade_flag as tradeflag  "
			+ " from purchase_invoice_hdr_temp pinhdr LEFT JOIN VENDOR_MASTER supp on Supp.ACCT_HEAD_CODE = Pinhdr.Supplier "
			+ " LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = Pinhdr.COMPANY_CODE "
			+ " LEFT JOIN QUOTATION_FILES QF ON QF.QUOTATION_NO = Pinhdr.invoice_no where invoice_no=? limit 1";
	
	
	
	
	/*public static final String GET_PURCHASE_INVOICE_DTL_VIEW = "select ACT_NAME as accountHeadCode,Ahm.Acct_Head_Name accountHeadName, SHT_DETAILS as shortDetail,pindtl.CURRENCY as currency, "
			+ "EXCHANGE_RATE as exchangeRate,BC_AMOUNT as bcAmount ,TC_AMOUNT as tcAmount, "
			+ "COALESCE(VESSEL,'') as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName,COALESCE(VOYAGE,'') voyageCode, COALESCE(VOYAGE,'') voyageName,"
			+ "COALESCE(SECTOR,'') as sectorCode,COALESCE(serv.Sector_Name,'') sectorName,SUBGROUP_CODE as subGrpCode, sg.sub_group_acct_name subGroupName, "
			+ "SL_NO as siNo, SUB_ACCOUNT_CODE as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'')  || COALESCE(payer_name,'')  || COALESCE(SM.name,'') as subAccountName, "
			+ "EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,pindtl.LOCATION as countryCode, "
			+ "CUSTOMER as customerCode,SUPPLIER as supplierCode,Pindtl.DESIGNATION as designationCode,pindtl.COMPANY as companyCode,CM.company_name as companyName,CM.SHORT_NAME companyShortName,COST_CENTER as costCenter, "
			+ "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,pindtl.DEPARTMENT as departmentCode, coalesce(vat_percent,'0.0')::numeric as vatTaxPercent, coalesce(vat_ex_rate,'0.0')::numeric as vatTaxExcRate, coalesce(vat_amount,'0.0')::numeric as vatTaxAmount, coalesce(vat_bc_amount,'0.0')::numeric as vatTaxBcAmount "
			+ "from PURCHASE_INVOICE_DTL pindtl  LEFT JOIN ACCOUNT_HEAD_MASTER ahm on Ahm.Acct_Head_Code = Pindtl.Act_Name "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
			+ "left join payer_master payer on payer.ACCT_HEAD_CODE = pindtl.Sub_Account_Code  "
			+ "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
			+ "left join STAFF_MASTER SM ON SM.ACCT_CODE = pindtl.Sub_Account_Code "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Pindtl.Vessel  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = Pindtl.Voyage "
			+ "LEFT JOIN Sector_Master serv on serv.Sector_Code = Pindtl.SECTOR   LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=pindtl.COMPANY "
			+ "where PURCHASE_INV_NO=? order by SL_NO";*/
	
/*	public static final String GET_PURCHASE_INVOICE_DTL_VIEW = "select  ACT_NAME as accountHeadCode,ACT_NAME||'-'||Ahm.Acct_Head_Name accountHeadName, SHT_DETAILS as shortDetail,pindtl.CURRENCY as currency, "
			+ "pindtl.EXCHANGE_RATE as exchangeRate,pindtl.BC_AMOUNT as bcAmount ,pindtl.TC_AMOUNT as tcAmount, "
			+ "COALESCE(pindtl.VESSEL,'') as vesselCode,COALESCE(vess.Vessel_Name,ac.vessel) as vesselName,COALESCE(pindtl.VOYAGE,'') voyageCode, COALESCE(pindtl.VOYAGE,ac.voyage) voyageName, "
			+ "COALESCE(SECTOR,'') as sectorCode,COALESCE(serv.Sector_Name,'') sectorName,SUBGROUP_CODE as subGrpCode, sg.sub_group_acct_name subGroupName, "
			+ "SL_NO as siNo,pindtl.SUB_ACCOUNT_CODE as subAccountCode, pindtl.SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'')  || COALESCE(payer_name,'')  || COALESCE(SM.name,'') || COALESCE(vess1.vessel_name,'') as subAccountName, "
			+ "EMPLOYEE as employeeCode,PORT as portCode,pindtl.AGENT as agentCode,pindtl.LOCATION as countryCode, "
			+ "CUSTOMER as customerCode,SUPPLIER as supplierCode,Pindtl.DESIGNATION as designationCode,pindtl.COMPANY as companyCode,pindtl.COMPANY||'-'||CM.company_name as companyName,CM.SHORT_NAME companyShortName,COST_CENTER as costCenter, "
			+ "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,pindtl.DEPARTMENT as departmentCode, coalesce(vat_percent,'0.0')::numeric as vatTaxPercent, coalesce(vat_ex_rate,'0.0')::numeric as vatTaxExcRate, coalesce(vat_amount,'0.0')::numeric as vatTaxAmount, coalesce(vat_bc_amount,'0.0')::numeric as vatTaxBcAmount "
			+ " ,jvtype as jvType, (select JV_TYPE_NAME from JV_TYPE_MASTER where JV_TYPE_CODE = jvtype) as jvTypeName from PURCHASE_INVOICE_DTL pindtl  LEFT JOIN ACCOUNT_HEAD_MASTER ahm on Ahm.Acct_Head_Code = Pindtl.Act_Name "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
			+ "left join payer_master payer on payer.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
			+ "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
			+ "left join STAFF_MASTER SM ON SM.ACCT_CODE = pindtl.Sub_Account_Code "
			+ "LEFT JOIN VESSEL_MASTER vess1 on vess1.vessel_code = Pindtl.Sub_Account_Code "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Pindtl.Vessel  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = Pindtl.Voyage "
			+ "LEFT JOIN Sector_Master serv on serv.Sector_Code = Pindtl.SECTOR   LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=pindtl.COMPANY "
			+ "left join agent_correction ac on ac.agent_claim_id = pindtl.sht_details "
			+ "where PURCHASE_INV_NO= ? order by SL_NO";*/
	
	public static final String GET_PURCHASE_INVOICE_DTL_VIEW =""
	+ "select distinct ACT_NAME as accountHeadCode,ACT_NAME||'-'||Ahm.Acct_Head_Name accountHeadName, SHT_DETAILS as shortDetail,pindtl.CURRENCY as currency, "
	+ "			pindtl.EXCHANGE_RATE as exchangeRate,pindtl.BC_AMOUNT as bcAmount ,pindtl.TC_AMOUNT as tcAmount, "
	+ "			COALESCE(pindtl.VESSEL,'') as vesselCode,COALESCE(vess.Vessel_Name,ac.vessel,svs.vessel_name) as vesselName,COALESCE(pindtl.VOYAGE,'') voyageCode, COALESCE(pindtl.VOYAGE,ac.voyage) voyageName, "
	+ "			COALESCE(SECTOR,'') as sectorCode,COALESCE(serv.Sector_Name,svs2.sector_id,'') sectorName,SUBGROUP_CODE as subGrpCode, sg.sub_group_acct_name subGroupName, "
	+ "			SL_NO as siNo,pindtl.SUB_ACCOUNT_CODE as subAccountCode, pindtl.SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'')  || COALESCE(payer_name,'')  || COALESCE(SM.name,'') || COALESCE(vess1.vessel_name,'') as subAccountName, "
	+ "			EMPLOYEE as employeeCode,case when null_or_empty(PORT_SEQUENCE)=false then PORT_SEQUENCE||'-'||PORT else PORT end as portCode,pindtl.AGENT as agentCode,pindtl.LOCATION as countryCode, "
	+ "			CUSTOMER as customerCode,SUPPLIER as supplierCode,Pindtl.DESIGNATION as designationCode,pindtl.COMPANY as companyCode,pindtl.COMPANY||'-'||CM.company_name as companyName,CM.SHORT_NAME companyShortName,COST_CENTER as costCenter, "
	+ "			QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,pindtl.DEPARTMENT as departmentCode, coalesce(vat_percent,'0.0')::numeric as vatTaxPercent, coalesce(vat_ex_rate,'0.0')::numeric as vatTaxExcRate, coalesce(vat_amount,'0.0')::numeric as vatTaxAmount, coalesce(vat_bc_amount,'0.0')::numeric as vatTaxBcAmount "
	+ "			 ,jvtype as jvType, (select JV_TYPE_NAME from JV_TYPE_MASTER where JV_TYPE_CODE = jvtype) as jvTypeName,COALESCE(pindtl.local_amt_aed,0) as localAmt from PURCHASE_INVOICE_DTL pindtl  LEFT JOIN ACCOUNT_HEAD_MASTER ahm on Ahm.Acct_Head_Code = Pindtl.Act_Name "
	+ "			LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
	+ "			left join mlo_master mlo on mlo.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
	+ "			left join payer_master payer on payer.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
	+ "			left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
	+ "			left join STAFF_MASTER SM ON SM.ACCT_CODE = pindtl.Sub_Account_Code "
	+ "			LEFT JOIN VESSEL_MASTER vess1 on vess1.vessel_code = Pindtl.Sub_Account_Code "
	+ "			LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Pindtl.Vessel  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = Pindtl.Voyage "
	+ "			left join safeen_voyage svs on svs.vessel_id=Pindtl.Vessel "
	+ "			left join safeen_voyage svs1 on svs1.voyage_id=Pindtl.Voyage "
	+ "			left join safeen_voyage svs2 on svs2.sector_id=Pindtl.SECTOR "
	+ "			LEFT JOIN Sector_Master serv on serv.Sector_Code = Pindtl.SECTOR   LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=pindtl.COMPANY "
	+ "			left join agent_correction ac on ac.agent_claim_id = pindtl.sht_details "
	+ "			where PURCHASE_INV_NO= ? order by SL_NO";
	


	public static final String GET_PURCHASE_INVOICE_DTL_PENDING_VIEW = "select ACT_NAME as accountHeadCode,Ahm.Acct_Head_Name accountHeadName, SHT_DETAILS as shortDetail,pindtl.CURRENCY as currency, "
			+ "EXCHANGE_RATE as exchangeRate,BC_AMOUNT as bcAmount ,TC_AMOUNT as tcAmount, "
			+ "COALESCE(VESSEL,'') as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName,COALESCE(VOYAGE,'') voyageCode, COALESCE(VOYAGE,'') voyageName,"
			+ "COALESCE(SECTOR,'') as sectorCode,COALESCE(serv.Sector_Name,'') sectorName,SUBGROUP_CODE as subGrpCode, sg.sub_group_acct_name subGroupName, "
			+ "SL_NO as siNo, SUB_ACCOUNT_CODE as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'')  || COALESCE(payer_name,'')  || COALESCE(SM.name,'') || COALESCE(vess1.vessel_name,'')  as subAccountName, "
			+ "EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,pindtl.LOCATION as countryCode, "
			+ "CUSTOMER as customerCode,SUPPLIER as supplierCode,Pindtl.DESIGNATION as designationCode,pindtl.COMPANY as companyCode,CM.company_name as companyName,CM.SHORT_NAME companyShortName,COST_CENTER as costCenter, "
			+ "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,pindtl.DEPARTMENT as departmentCode,"
			+ "vat_percent as vatTaxPercent,vat_ex_rate as vatTaxExcRate, vat_amount as vatTaxAmount, vat_bc_amount as vatTaxBcAmount"
			+ " ,jvtype as jvType from PURCHASE_INVOICE_DTL_TEMP pindtl LEFT JOIN ACCOUNT_HEAD_MASTER ahm on Ahm.Acct_Head_Code = Pindtl.Act_Name " 
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
			+ "left join payer_master payer on payer.ACCT_HEAD_CODE = pindtl.Sub_Account_Code  "
			+ "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
			+ "left join STAFF_MASTER SM ON SM.ACCT_CODE = pindtl.Sub_Account_Code "
			+ "LEFT JOIN VESSEL_MASTER vess1 on vess.vessel_code = Pindtl.Sub_Account_Code "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Pindtl.Vessel  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = Pindtl.Voyage "
			+ "LEFT JOIN Sector_Master serv on serv.Sector_Code = Pindtl.SECTOR   LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=pindtl.COMPANY "
			+ "where PURCHASE_INV_NO=? order by SL_NO";

	
	/*public static final String GET_PURCHASE_INVOICE_DTL_PENDINGLIST_VIEW =	"select ACT_NAME as accountHeadCode,Ahm.Acct_Head_Name accountHeadName, SHT_DETAILS as shortDetail,pindtl.CURRENCY as currency, "
	+ "EXCHANGE_RATE as exchangeRate,BC_AMOUNT as bcAmount ,TC_AMOUNT as tcAmount, "
	+ "COALESCE(VESSEL,'') as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName,COALESCE(VOYAGE,'') voyageCode, COALESCE(VOYAGE,'') voyageName,"
	+ "COALESCE(SECTOR,'') as sectorCode,COALESCE(serv.Sector_Name,'') sectorName,SUBGROUP_CODE as subGrpCode, sg.sub_group_acct_name subGroupName, "
	+ "SL_NO as siNo, SUB_ACCOUNT_CODE as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'')  || COALESCE(payer_name,'')  || COALESCE(SM.name,'') as subAccountName, "
	+ "EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,pindtl.LOCATION as countryCode, "
	+ "CUSTOMER as customerCode,SUPPLIER as supplierCode,Pindtl.DESIGNATION as designationCode,pindtl.COMPANY as companyCode,CM.company_name as companyName,CM.SHORT_NAME companyShortName,COST_CENTER as costCenter, "
	+ "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,pindtl.DEPARTMENT as departmentCode,"
	+ "coalesce(vat_percent,'0.0')::numeric as vatTaxPercent, coalesce(vat_ex_rate,'0.0')::numeric as vatTaxExcRate, "
	+ "coalesce(vat_amount,'0.0')::numeric as vatTaxAmount, coalesce(vat_bc_amount,'0.0')::numeric as vatTaxBcAmount"
	+ "  from PURCHASE_INVOICE_DTL_TEMP pindtl  LEFT JOIN ACCOUNT_HEAD_MASTER ahm on Ahm.Acct_Head_Code = Pindtl.Act_Name  "
	+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
	+ "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
	+ "left join payer_master payer on payer.ACCT_HEAD_CODE = pindtl.Sub_Account_Code  "
	+ "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
	+ "left join STAFF_MASTER SM ON SM.ACCT_CODE = pindtl.Sub_Account_Code "
	+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Pindtl.Vessel  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = Pindtl.Voyage "
	+ "LEFT JOIN Sector_Master serv on serv.Sector_Code = Pindtl.SECTOR   LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=pindtl.COMPANY "
	+ " where PURCHASE_INV_NO=? and  case when ACT_NAME='10090023' and  BC_AMOUNT=0 and TC_AMOUNT=0 then ACT_NAME!='10090023' "
	+ " when ACT_NAME='10090027' and  BC_AMOUNT=0 and TC_AMOUNT=0 then ACT_NAME!='10090027' else 1=1 end  order by SL_NO";*/
	
	/*public static final String GET_PURCHASE_INVOICE_DTL_PENDINGLIST_VIEW ="select ACT_NAME as accountHeadCode,Ahm.Acct_Head_Name accountHeadName, SHT_DETAILS as shortDetail,pindtl.CURRENCY as currency," 
			+ "Pindtl.EXCHANGE_RATE as exchangeRate,payer.payer_name as subaccountHeadCode,pindtl.BC_AMOUNT as bcAmount ,pindtl.TC_AMOUNT as tcAmount, "
			+ "COALESCE(pindtl.VESSEL,'') as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName,COALESCE(pindtl.VOYAGE,'') voyageCode, COALESCE(pindtl.VOYAGE,'') voyageName, "
			+ "COALESCE(pindtl.SECTOR,'') as sectorCode,COALESCE(serv.Sector_Name,'') sectorName,pindtl.SUBGROUP_CODE as subGrpCode, sg.sub_group_acct_name subGroupName, "
			+ "SL_NO as siNo, pindtl.SUB_ACCOUNT_CODE as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer_name,'') || COALESCE(SM.name,'') as subAccountName, "
			+ "pindtl.EMPLOYEE as employeeCode,pindtl.PORT as portCode,pindtl.AGENT as agentCode,pindtl.LOCATION as countryCode, " 
			+ "pindtl.CUSTOMER as customerCode,pindtl.SUPPLIER as supplierCode,Pindtl.DESIGNATION as designationCode,pindtl.COMPANY as companyCode,CM.company_name as companyName,CM.SHORT_NAME companyShortName,COST_CENTER as costCenter," 
			+ "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,pindtl.DEPARTMENT as departmentCode, "
			+ "coalesce(vat_percent,'0.0')::numeric as vatTaxPercent, coalesce(vat_ex_rate,'0.0')::numeric as vatTaxExcRate, "
			+ "coalesce(vat_amount,'0.0')::numeric as vatTaxAmount, coalesce(vat_bc_amount,'0.0')::numeric as vatTaxBcAmount"
			+ " from PURCHASE_INVOICE_DTL_TEMP pindtl LEFT JOIN ACCOUNT_HEAD_MASTER ahm on Ahm.Acct_Head_Code = Pindtl.Act_Name "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
			+ "LEFT JOIN PURCHASE_INVOICE_HDR_TEMP pinhdr on pinhdr.invoice_no=pindtl.purchase_inv_no "
			+ "left join payer_master payer on payer.ACCT_HEAD_CODE = pinhdr.Sub_Account_Code "
			+ "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
			+ "left join STAFF_MASTER SM ON SM.ACCT_CODE = pindtl.Sub_Account_Code "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Pindtl.Vessel LEFT JOIN Voyage on Voyage.VOYAGE_ID = Pindtl.Voyage "
			+ "LEFT JOIN Sector_Master serv on serv.Sector_Code = Pindtl.SECTOR LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=pindtl.COMPANY "
			+ "where PURCHASE_INV_NO=? and case when ACT_NAME='10090023' and pindtl.BC_AMOUNT=0 and pindtl.TC_AMOUNT=0 then ACT_NAME!='10090023' "
			+ " when ACT_NAME='10090027' and pindtl.BC_AMOUNT=0 and pindtl.TC_AMOUNT=0 then ACT_NAME!='10090027' else 1=1 end order by SL_NO";*/

	public static final String GET_PURCHASE_INVOICE_DTL_PENDINGLIST_VIEW ="select ACT_NAME as accountHeadCode,Ahm.Acct_Head_Name accountHeadName, SHT_DETAILS as shortDetail,pindtl.CURRENCY as currency, "
			+ "Pindtl.EXCHANGE_RATE as exchangeRate,payer.payer_name as subaccountHeadCode,pindtl.BC_AMOUNT as bcAmount ,pindtl.TC_AMOUNT as tcAmount, "
			+ "COALESCE(pindtl.VESSEL,'') as vesselCode,COALESCE(vess.Vessel_Name,ac.vessel) as vesselName,COALESCE(pindtl.VOYAGE,'') voyageCode, COALESCE(pindtl.VOYAGE,ac.voyage) voyageName, "
			+ "COALESCE(pindtl.SECTOR,'') as sectorCode,COALESCE(serv.Sector_Name,'') sectorName,pindtl.SUBGROUP_CODE as subGrpCode, sg.sub_group_acct_name subGroupName, "
			+ "SL_NO as siNo, pindtl.SUB_ACCOUNT_CODE as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer_name,'') || COALESCE(SM.name,'') as subAccountName, "
			+ "pindtl.EMPLOYEE as employeeCode,case when null_or_empty(PORT_SEQUENCE)=false then PORT_SEQUENCE||'-'||pindtl.PORT else pindtl.PORT end as portCode,pindtl.AGENT as agentCode,pindtl.LOCATION as countryCode, "
			+ "pindtl.CUSTOMER as customerCode,pindtl.SUPPLIER as supplierCode,Pindtl.DESIGNATION as designationCode,pindtl.COMPANY as companyCode,CM.company_name as companyName,CM.SHORT_NAME companyShortName,COST_CENTER as costCenter, "
			+ "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,pindtl.DEPARTMENT as departmentCode, "
			+ "coalesce(vat_percent,'0.0')::numeric as vatTaxPercent, coalesce(vat_ex_rate,'0.0')::numeric as vatTaxExcRate, "
			+ "coalesce(vat_amount,'0.0')::numeric as vatTaxAmount, coalesce(vat_bc_amount,'0.0')::numeric as vatTaxBcAmount "
			+ " ,jvtype as jvType from PURCHASE_INVOICE_DTL_TEMP pindtl LEFT JOIN ACCOUNT_HEAD_MASTER ahm on Ahm.Acct_Head_Code = Pindtl.Act_Name "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
			+ "LEFT JOIN PURCHASE_INVOICE_HDR_TEMP pinhdr on pinhdr.invoice_no=pindtl.purchase_inv_no "
			+ "left join payer_master payer on payer.ACCT_HEAD_CODE = pinhdr.Sub_Account_Code "
			+ "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = pindtl.Sub_Account_Code "
			+ "left join STAFF_MASTER SM ON SM.ACCT_CODE = pindtl.Sub_Account_Code "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Pindtl.Vessel LEFT JOIN Voyage on Voyage.VOYAGE_ID = Pindtl.Voyage "
			+ "LEFT JOIN Sector_Master serv on serv.Sector_Code = Pindtl.SECTOR LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=pindtl.COMPANY "
			+ "left join agent_correction ac on ac.agent_claim_id = pindtl.sht_details "
			+ "where PURCHASE_INV_NO=? and case when ACT_NAME='10090023' and pindtl.BC_AMOUNT=0 and pindtl.TC_AMOUNT=0 then ACT_NAME!='10090023' "
			+ "when ACT_NAME='10090027' and pindtl.BC_AMOUNT=0 and pindtl.TC_AMOUNT=0 then ACT_NAME!='10090027' else 1=1 end order by SL_NO";



	
	
	public static String GET_JV_INTRA_DTL_VIEW = "select JOURNAL_ACCOUNT_HEAD as accountHeadCode,JOURNAL_ACCOUNT_HEAD||'-'||Ahm.Acct_Head_Name accountHeadName, JOURNAL_NARRATION as shortDetail, "
			+ "JVD.JOURNAL_CURRENCY as currency,  JOURNAL_EXCHANGE_RATE as exchangeRate,(JOURNAL_DEBITUSD - JOURNAL_CREDITUSD) as bcAmount, "
			+ "(JOURNAL_DEBIT-JOURNAL_CREDIT) as tcAmount,  COALESCE(JOURNAL_VESSEL,'') as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName,COALESCE(JOURNAL_VOYAGE,'') as voyageCode, COALESCE(JOURNAL_VOYAGE,'') voyageName,"
			+ "COALESCE(JOURNAL_SECTOR,'') as sectorCode,COALESCE(serv.Sector_Name,'') sectorName,SUB_GROUP_CODE as subGrpCode, sg.sub_group_acct_name subGroupName, "
			+ "SL_NO as siNo, SUB_ACCOUNT_CODE as subAccountCode,SUB_ACCOUNT_CODE||'-'||COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'')  || COALESCE(SM.name,'') as subAccountName, "
			+ "EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,JVD.LOCATION as countryCode, "
			+ "CUSTOMER as customerCode,SUPPLIER as supplierCode,JVD.DESIGNATION as designationCode,JVD.COMPANY as companyCode,JVD.COMPANY||'-'||CM.company_name as companyName,CM.SHORT_NAME companyShortName,COST_CENTER as costCenter, "
			+ "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,JVD.JOURNAL_DEPARTMENT as departmentCode "
			+ "from JOURNALVOUCHER_DTL JVD  LEFT JOIN ACCOUNT_HEAD_MASTER ahm on Ahm.Acct_Head_Code = JVD.JOURNAL_ACCOUNT_HEAD "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code " + "left join mlo_master mlo on mlo.mlo_code = JVD.Sub_Account_Code "
			+ "left join Vendor_Master vend on Vend.Vendor_Code = JVD.Sub_Account_Code " + "left join STAFF_MASTER SM ON SM.ACCT_CODE = JVD.Sub_Account_Code "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = JVD.JOURNAL_VESSEL  LEFT JOIN Voyage  on Voyage.VOYAGE_ID = JVD.JOURNAL_VOYAGE "
			+ "LEFT JOIN Sector_Master serv on serv.Sector_Code = JVD.JOURNAL_SECTOR   LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=JVD.COMPANY " + "where JOURNAL_NO=?";

	public static String sGetPartyInvNo = "select invoice_no from purchase_invoice_hdr  where partyinvoice_no  =?";

	public static String sGetPINExists = "select  invoice_no from purchase_invoice_hdr  where  supplier=? and description =? and  bc_amount =? and  partyinvoice_no = ?";

	public static final String SAVE_PUR_INV_DUE_DATE_DTL = "INSERT INTO PURCHASE_INV_DUE_DATE (PURCHASE_INV_NO,DUE_DT,TC_AMOUNT,BC_AMOUNT,SL_NO,INVOICE_NO_WITH_DUE) VALUES (?,to_date(?,'dd-mm-yy'),?,?,?,?) ";
	public static final String SAVE_PUR_INV_DUE_DATE_DTL_TEMP = "INSERT INTO PURCHASE_INV_DUE_DATE_TEMP (PURCHASE_INV_NO,DUE_DT,TC_AMOUNT,BC_AMOUNT,SL_NO,INVOICE_NO_WITH_DUE) VALUES (?,to_date(?,'dd-mm-yy'),?,?,?,?) ";

	public static final String GET_PURCHASE_INVOICE_NO_FOR_BULK_PI = "select INVOICE_NO from purchase_invoice_hdr where invoice_no between ? and ?";

	public static final String GET_VESSEL_CODE = "Select VESSEL_CODE from Vessel_Master WHERE VESSEL_NAME=?";

	public static final String GET_SECTOR_CODE = "select Sector_Code from sector_master where sector_name=? ";

	public static final String GET_PIN_STATUS = "select COALESCE(REVERSE_PIN,'N') as reversePIN from PURCHASE_INVOICE_HDR WHERE INVOICE_NO =? ";

	public static final String get_pin_date = "select  to_char(invoice_dt,'dd/mm/yyyy') as invoicedate from PURCHASE_INVOICE_HDR WHERE INVOICE_NO =?";

	public static final String INSERT_PIN_MULTI_DUE_DATE_DTL = "insert into purchase_inv_due_date (PURCHASE_INV_NO,DUE_DT,TC_AMOUNT,BC_AMOUNT,SL_NO,INVOICE_NO_WITH_DUE) "
			+ "select ?,due_dt,0-tc_amount,0-bc_amount,sl_no,? from purchase_inv_due_date where purchase_inv_no  =? ";

	public static final String UPDATE_JVNO_PIN_HDR = "UPDATE PURCHASE_INVOICE_HDR SET JV_NO = ? WHERE INVOICE_NO=?";

	public static final String UPDATE_ACTUAL_PIN_NO_CASHBANK_HDR = "UPDATE PURCHASE_INVOICE_HDR SET ACTUAL_PIN_NO = ? WHERE INVOICE_NO=? ";

	public static final String UPDATE_PIN_HDR_STATUS = "UPDATE PURCHASE_INVOICE_HDR SET REVERSE_PIN='Y' WHERE INVOICE_NO=?";
	public static final String SAVE_PUR_INV_DUE_DATE_DTL_REV = "INSERT INTO PURCHASE_INV_DUE_DATE (PURCHASE_INV_NO,DUE_DT,TC_AMOUNT,BC_AMOUNT,SL_NO,INVOICE_NO_WITH_DUE) VALUES (?,to_date(?,'dd-mm-yy'),?,?,?,?) ";

	public static final String GET_DTL = "select PURCHASE_INV_NO,due_dt,0-tc_amount,0-bc_amount,sl_no,INVOICE_NO_WITH_DUE from purchase_inv_due_date where purchase_inv_no  =?";

	/*
	 * public static final String GET_SUB_ACCOUNT_CODE_VENDOR =
	 * "select ACCT_HEAD_CODE from vendor_master where vendor_name =? "; public
	 * static final String GET_SUB_ACCOUNT_CODE_PAYER =
	 * "select ACCT_HEAD_CODE  from payer_master where payer_name =? ";
	 */
	public static final String GET_SUB_ACCOUNT_CODE_CUSTOMER =

	" select   ACCT_HEAD_CODE as subacct from  (   select ACCT_HEAD_CODE , vendor_name as nameb from vendor_master union "
			+ " select ACCT_HEAD_CODE , payer_name as nameb from payer_master union " + "  select ACCT_HEAD_CODE , mlo_name as nameb from mlo_master ) as t"
			+ "   where nameb = ? ";

	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION = "select * from HEADER_GENERAL_LEDGER_NEW(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	//public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION_NEW = "select * from header_general_ledger_new_pin(?,?,?,?,?,?,?,?,?,?,?::varchar,?,?,?,?,?,?::varchar,?,?,?,?)";

	public static final String CALL_HEADER_GENERAL_LEDGER_FUNCTION_NEW = "select * from public.header_general_ledger_new_pin(?, ?, ?, ?, ?, ?, ?, ?, ?, ?::varchar, ?::varchar, ?, ?, ?, ?, ?, ?::varchar, ?, ?, ?, ?)";


	public static String update_verify = "update purchase_invoice_hdr set is_verified = 'true',verified_by = ? where invoice_no = ?";

	public static final String checkVat = "select count(*) from ap_vat_mapping avm inner join tax t on t.tax_account_id=avm.tax_account_code  where avm.account_head_code = ? and "
			+ " supplier_type=(select client_type from vendor_master vm inner join country_master cm on vm.vendor_country_id=cm.country_id where acct_head_code = ?) and company=? and from_date <= current_date";

	public static final String getVatTax = "select tax_account_code as vatTaxAcctCode, (select acct_head_name from account_head_master where acct_head_code=tax_account_code) as vatTaxAcctName, tax_percentage as vatTaxPercent, '3.6725'::numeric as vatTaxExcRate from ap_vat_mapping avm inner join tax t on t.tax_account_id=avm.tax_account_code  where avm.account_head_code = ? and "
			+ " supplier_type=(select client_type from vendor_master vm inner join country_master cm on vm.vendor_country_id=cm.country_id where acct_head_code = ?) and company=? and from_date <= current_date";

	public static String GET_DRAFT_NUMBER_CA_DRAFT_PIN = " SELECT CASE WHEN MAX(invoice_no) IS NULL  THEN 'DCHPI00001'"
			+ "  ELSE  rpad(MAX(invoice_no),5,'DCHPI')|| lpad(cast(cast((SUBSTRING(MAX(invoice_no),7)) as int)+1" + "  as text),5,'0') END FROM purchase_invoice_hdr_tempCHA";

	public static final String sAddPurchaseInvoice_draft_CA_PIN = "INSERT INTO purchase_invoice_hdr_tempCHA (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ " CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,REF_NO,DRAFT_MODE,charter_hirecode,charter_name,statement_code,vessel_name,days,charter_amt)  "
			+ " VALUES(?,now(),COALESCE(?,'-'), ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String SAVE_PURCHASE_INVOICE_DTL_TEMP_CA_PIN = " INSERT INTO purchase_invoice_dtl_tempCHA(PURCHASE_INV_NO,ACT_NAME,SHT_DETAILS,CURRENCY,EXCHANGE_RATE,BC_AMOUNT ,TC_AMOUNT,DEPARTMENT,VESSEL, "
			+ " VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE ,PORT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER, "
			+ " QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE,FROM_DATE,TO_DATE) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,to_date(? ,'dd-mm-yyyy'),to_date(? ,'dd-mm-yyyy'))";

	public static final String sGetPurchaseInvoiceHdrList_draft_DAshboard = "select d.invoice_no purchaseDraftNo, d.draft_mode as draftMode ,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo, "
			+ "to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, "
			+ "to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description, "
			+ "d.supplier supplier, d.charter_hirecode charterHire,d.charter_name as charterName,d.vessel_name as vesselName,d.statement_code as statemnetCode, "
			+ "COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company  "
			+ "  from PURCHASE_INVOICE_HDR_TEMPCHA d  "
			+ "left join vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier "
			+ " where d.due_dt::date>=to_date('28/09/2022','dd/mm/yyyy') and pin_no is null and d.company_code='C0001' "
			+ " and (d.invoice_no,d.charter_hirecode) not in (select draftinv,chrtcode from exclude_charter_hire_dashboard) ";

	public static final String sGetPurchaseInvoiceHdrList_draft_DAshboard_Edit = "select d.invoice_no purchaseDraftNo, d.draft_mode as draftMode ,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo, "
			+ "to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo, "
			+ "to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description, "
			+ "d.supplier supplier, d.charter_hirecode charterHire,d.charter_name as charterName,d.vessel_name as vesselName,d.statement_code as statemnetCode, "
			+ "COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company  "
			+ "  from PURCHASE_INVOICE_HDR_TEMPCHA d  "
			+ "left join vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier where d.invoice_no=? ";

	public static String GET_PURCHASE_INVOICE_DTL_TEMP_EDIT = " select ACT_NAME as accountHeadCode,SHT_DETAILS as shortDetail,CURRENCY as currency, "
			+ "  EXCHANGE_RATE as exchangeRate,BC_AMOUNT as bcAmount ,TC_AMOUNT as tcAmount, "
			+ " VESSEL as vesselCode,VOYAGE as voyageCode ,SECTOR as sectorCode,SUBGROUP_CODE as subGrpCode ,SL_NO as siNo , "
			+ " SUB_ACCOUNT_CODE as subAccountCode,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode, "
			+ " CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as company,COST_CENTER as costCenter, "
			+ " QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,DEPARTMENT as departmentCode,to_date(from_date,'dd/mm/yyyy')::varchar fromDate,"
			+ "to_date(to_date,'dd/mm/yyyy')::varchar toDate " + " from PURCHASE_INVOICE_DTL_TEMPCHA where PURCHASE_INV_NO= ? order by SL_NO ";

	public static String UPDATE_CH_DRAFT = "update purchase_invoice_hdr_tempcha set pin_no = ? where invoice_no = ?";

	public static final String sGetPurchaseInvoiceHdrList_draft_PIN_APPROVAL = " select d.invoice_no purchaseDraftNo, d.draft_mode as draftMode ,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy') dueDate,d.partyinvoice_no partyInvoiceNo,"
			+ "to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier, ur.is_delete urIsDelete, ur.is_modify urIsEdit, ur.is_print urIsPrint, ur.is_view urIsView,"
			+ " COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company from PURCHASE_INVOICE_HDR_TEMP_ins d left join"
			+ " vendor_master vm on vm.acct_head_code = d.supplier left join mlo_master mlo on mlo.mlo_code=d.supplier   left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code where form_code = ? and user_id = ? and d.invoice_no like 'IPI%' order by purchaseDraftNo desc";

	public static String GET_DRAFT_NUMBER_INSURANCE = " SELECT CASE WHEN MAX(invoice_no) IS NULL  THEN 'IPI00001'"
			+ "  ELSE  rpad(MAX(invoice_no),3,'IPI')|| lpad(cast(cast((SUBSTRING(MAX(invoice_no),4)) as int)+1" + "  as text),3,'0') END FROM purchase_invoice_hdr_temp_ins";
	public static String sGetPIN_DTL_DRAFT_INSURANCE_APPROVE_EDIT = " select ACT_NAME as accountHeadCode,SHT_DETAILS as shortDetail,CURRENCY as currency, "
			+ "  EXCHANGE_RATE as exchangeRate,BC_AMOUNT as bcAmount ,TC_AMOUNT as tcAmount, "
			+ " VESSEL as vesselCode,VOYAGE as voyageCode ,SECTOR as sectorCode,SUBGROUP_CODE as subGrpCode ,SL_NO as siNo , "
			+ " SUB_ACCOUNT_CODE as subAccountCode,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode, "
			+ " CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ " QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,DEPARTMENT as departmentCode,to_char(from_date,'dd/mm/yyyy') fromDate, "
			+ " to_char(to_date,'dd/mm/yyyy') toDate from PURCHASE_INVOICE_DTL_TEMP_ins where PURCHASE_INV_NO= ? order by SL_NO ";

	public static String sGetPIN_HDR_DRAFT_INSURANCE_APPROVE_EDIT = "select invoice_no purchaseDraftNo,draft_mode as draftMode ,to_char(invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate, "
			+ " purchase_no purchaseOrderNo,to_char(due_dt,'dd/mm/yyyy') dueDate,partyinvoice_no partyInvoiceNo, "
			+ " to_char(partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,currency currency, "
			+ " exchange_rate exgRate,description description,supplier supplier, "
			+ " BC_AMOUNT bcAmount,TC_AMOUNT tcAmount, " + " company_code company,JV_NO as jvNo from PURCHASE_INVOICE_HDR_TEMP_ins where invoice_no=?";

	public static String GET_COUNT = "select count (*) from purchase_invoice_hdr_tempCHA where charter_hirecode=? and charter_name = ? and vessel_name =? and TC_AMOUNT=? and statement_code =? ";

	public static String accountheadtype="select acct_head_for from account_head_master  where acct_head_code=?";

	public static final String GET_MAX_PIN_DU = "select max(invoice_no) from purchase_invoice_hdr where invoice_no like'MPIN%'";

	public static final String GET_MAX_PIN_SINGAPORE = "select max(invoice_no) from purchase_invoice_hdr where invoice_no like'MSIPIN%'";

	public static final String DELETE_PIN_GI = "delete from general_ledger where particulars =?";

	public static final String DELETE_PIN_DTL = "delete from purchase_invoice_dtl where purchase_inv_no =?";

	public static final String DELETE_PIN_HDR = "delete from purchase_invoice_hdr where invoice_no =?";

//	public static final String GetPurchaseInvoicePendingList = "select * from ( select d.invoice_no purchaseDraftNo, d.draft_mode as draftMode ,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,"
//			+ "d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy')dueDate,d.partyinvoice_no partyInvoiceNo,	"
//			+ "to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,"
//			+ "d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier,d.supplier supplier,coalesce(GET_EMPNAME(d.created_by),'')  as createdName,to_char(d.created_dt,'dd/mm/yyyy') createdDt, ur.is_delete urIsDelete,"
//			+ "ur.is_modify urIsEdit, ur.is_print urIsPrint, "
//			+ "ur.is_view urIsView,	COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,coalesce(d.approve_status,'N') as approveStatus,"
//			+ "d.company_code company,created_dt from PURCHASE_INVOICE_HDR_TEMP d left join vendor_master vm on vm.acct_head_code = d.supplier "
//			+ "left join mlo_master mlo on mlo.mlo_code=d.supplier "
//			+ "left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code where form_code = ? and user_id = ? and d.company_code = ? and coalesce(d.approve_status,'N') ='N' )t  order by created_dt desc";
	
	public static final String GetPurchaseInvoicePendingList = "with filecount as (select quotation_no,count(*) filecount from quotation_files where quotation_no in(select invoice_no from purchase_invoice_hdr_temp)group by quotation_no)"
			+ " select * from ( select d.invoice_no purchaseDraftNo, d.draft_mode as draftMode ,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,"
			+ " d.purchase_no purchaseNo,to_char(d.due_dt,'dd/mm/yyyy')dueDate,d.partyinvoice_no partyInvoiceNo,	"
			+ " to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,"
			+ " d.currency currency,d.exchange_rate exgRate,d.description description,d.supplier supplier,d.supplier supplier,coalesce(GET_EMPNAME(d.created_by),'')  as createdName,to_char(d.created_dt,'dd/mm/yyyy') createdDt, ur.is_delete urIsDelete,"
			+ " ur.is_modify urIsEdit, ur.is_print urIsPrint, "
			+ " ur.is_view urIsView,	COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,coalesce(d.approve_status,'N') as approveStatus,d.company_code company,created_dt,"
			+ " case when coalesce(filecount,0) >0 then true else false end as fileexist, (select count(*) from quotation_files f where f.quotation_no=d.invoice_no) as filecount, case when null_or_empty(d.claim_id)=false then 'YES' else 'NO' end as claimid, coalesce(d.claim_id,0::text) as agentCorrectionId from PURCHASE_INVOICE_HDR_TEMP d "
			+ " left join vendor_master vm on vm.acct_head_code = d.supplier " + "left join mlo_master mlo on mlo.mlo_code=d.supplier "
			+ " left join filecount on quotation_no=d.invoice_no "
			+ " left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code where form_code = ? and user_id = ? and d.company_code = ? and coalesce(d.approve_status,'N') ='N' )t  order by created_dt desc";

	public static final String update_purchaseinvoice_hdr_temp = "UPDATE PURCHASE_INVOICE_HDR_TEMP set APPROVE_STATUS=?,APPROVED_BY=?, APPROVED_DATE=now() where invoice_no=? ";

	public static final String update_purchaseinvoice_hdr_temp_ACTUVAL_INV = "UPDATE PURCHASE_INVOICE_HDR_TEMP set original_pin=?  where invoice_no=? ";

	public static final String approve_status = "select approve_status  from PURCHASE_INVOICE_HDR where invoice_no = ?";

	public static final String saveAsMainHDR = "INSERT INTO purchase_invoice_hdr(invoice_no, invoice_dt, purchase_no, supplier, due_dt, currency, "
			+ " exchange_rate, description, tc_amount, bc_amount, partyinvoice_no, " + " partyinvoice_dt, department, vessel, voyage, sector, status,"
			+ " created_by, created_dt, modified_by, modified_dt, approved_by, " + " approved_date, company_code, is_danaos, danaos_invoice_no, main_account_code,"
			+ " sub_group_code, jv_no, ref_no, reverse_pin, actual_pin_no, verified_by, " + " is_verified)" + " select  "
			+ " ?, to_date(?,'dd/mm/yyyy'), purchase_no, supplier, due_dt,  currency," + " exchange_rate, description, tc_amount, bc_amount, partyinvoice_no, "
			+ " partyinvoice_dt, department, vessel, voyage, sector, status, " + " created_by, created_dt, modified_by, modified_dt, approved_by, "
			+ " approved_date, company_code, is_danaos, danaos_invoice_no, main_account_code, "
			+ " sub_group_code, jv_no, ref_no, reverse_pin, actual_pin_no, ?,true from PURCHASE_INVOICE_HDR_TEMP where invoice_no = ?";
	
	public static final String saveAsMainHDRClaim = "INSERT INTO purchase_invoice_hdr(invoice_no, invoice_dt, purchase_no, supplier, due_dt, currency, "
			+ " exchange_rate, description, tc_amount, bc_amount, partyinvoice_no, " + " partyinvoice_dt, department, vessel, voyage, sector, status,"
			+ " created_by, created_dt, modified_by, modified_dt, approved_by, " + " approved_date, company_code, is_danaos, danaos_invoice_no, main_account_code,"
			+ " sub_group_code, jv_no, ref_no, reverse_pin, actual_pin_no, verified_by, " + " is_verified,claim_id,msa_flag,trade_flag)" + " select  "
			+ " ?, to_date(?,'dd/mm/yyyy'), purchase_no, supplier, due_dt,  currency," + " exchange_rate, description, tc_amount, bc_amount, partyinvoice_no, "
			+ " partyinvoice_dt, department, vessel, voyage, sector, status, " + " created_by, created_dt, modified_by, modified_dt, approved_by, "
			+ " approved_date, company_code, is_danaos, danaos_invoice_no, main_account_code, "
			+ " sub_group_code, jv_no, ref_no, reverse_pin, actual_pin_no, ?,true,claim_id,msa_flag,trade_flag from PURCHASE_INVOICE_HDR_TEMP where invoice_no = ?";

	public static final String SELECT_PURCHASEDRAFET =  ""
			+ "SELECT (select original_pin from purchase_invoice_hdr_temp where invoice_no =?) as PURCHASE_INV_NO, act_name as accountHeadCode, sht_details as shortDetail, currency as currency, exchange_rate as exchangeRate, "
			+ "			   bc_amount as bcAmount,tc_amount as tcAmount, department as departmentCode, vessel as vesselCode, voyage as voyageCode, sector as sectorCode, subgroup_code as subGrpCode, "
			+ "			 sl_no, sub_account_code as subAccountCode, employee as employeeCode, case when null_or_empty(PORT_SEQUENCE)=false then PORT_SEQUENCE||'-'||PORT else PORT end as portCode, agent as agentCode, location as countryCode, customer as customerCode, "
			+ "			  supplier as supplierCode, designation as designationCode, company as companyCode, cost_center as costCenter, quantity_go as quantityGO, quantity_fo as quantityFO, "
			+ "			 port_sequence as portSequence, ref_no as refNo, asset_code, to_timestamp(from_date,'yyyy-mm-dd HH24:MI:SS.MS')::timestamp from_date, to_timestamp(to_date,'yyyy-mm-dd HH24:MI:SS.MS')::timestamp to_date,vat_percent,vat_amount,vat_bc_amount,vat_ex_rate "
			+ "			  ,jvtype as jvType from PURCHASE_INVOICE_DTL_TEMP where PURCHASE_INV_NO=?";
	
	public static final String SAVE_PURCHASE_INVOICE_DTL_MAIN = " INSERT INTO purchase_invoice_dtl (PURCHASE_INV_NO,ACT_NAME,SHT_DETAILS,CURRENCY,EXCHANGE_RATE,BC_AMOUNT ,TC_AMOUNT,DEPARTMENT,VESSEL, "
			+ " VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE ,PORT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER, "
			+ " QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE,FROM_DATE,TO_DATE,vat_percent,vat_amount,vat_bc_amount,vat_ex_rate,jvtype) "
			+ " SELECT (select original_pin from purchase_invoice_hdr_temp where invoice_no =?) as PURCHASE_INV_NO, act_name, sht_details, currency, exchange_rate, "
			+ "   bc_amount,tc_amount, department, vessel, voyage, sector, subgroup_code, "
			+ " sl_no, sub_account_code, employee, port, agent, location, customer, "
			+ "  supplier, designation, company, cost_center, quantity_go, quantity_fo, "
			+ " port_sequence, ref_no, asset_code, from_date, to_date,vat_percent,vat_amount,vat_bc_amount,vat_ex_rate  "
			+ "  ,jvtype as jvType from PURCHASE_INVOICE_DTL_TEMP where PURCHASE_INV_NO=?";
	
	
	public static final String GET_PIN_HDR_FOR_GL = " select  "
	+ " original_pin as puchaseInvoiceNo, TO_CHAR(invoice_dt,'DD/MM/YYYY')   as puchaseInvoiceDate, purchase_no, supplier, due_dt,  currency as currency, " + " exchange_rate, description, tc_amount, bc_amount, partyinvoice_no as partyInvoiceNo, "
	+ " TO_CHAR(partyinvoice_dt,'DD/MM/YYYY')  as partyInvoiceDate, department, vessel, voyage, sector, status, " + " created_by, created_dt, modified_by, modified_dt, approved_by, "
	+ " approved_date, company_code as company, is_danaos, danaos_invoice_no, main_account_code, "
	+ " sub_group_code, jv_no, ref_no, reverse_pin, actual_pin_no  from PURCHASE_INVOICE_HDR_TEMP where invoice_no = ?";

	public static final String deleteGLCreditIfExits = "delete from general_ledger where particulars=? and sl_no=0 ";

	public static final String sGetPurchaseInvoiceHdrList_draft_SOP = "select d.invoice_no purchaseDraftNo, d.draft_mode as draftMode ,to_char(d.invoice_dt,'dd/mm/yyyy') puchaseInvoiceDate,d.purchase_no purchaseNo, to_char(d.due_dt,'dd/mm/yyyy') dueDate,"
			+ " pss.purchase_inv_no partyInvoiceNo, to_char(d.partyinvoice_dt,'dd/mm/yyyy') partyInvoiceDate,d.currency currency,d.exchange_rate exgRate,d.description description, d.supplier supplier, pss.purchase_order_no purchaseOrderNo,d.vessel as vesselName,d.voyage as voyage, "
			+ " COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') supplierName,d.BC_AMOUNT bcAmount,d.TC_AMOUNT tcAmount,d.company_code company "
			+ " from purchase_invoice_hdr_temp d inner join po_surveyor_supplied pss on d.purchase_no=pss.purchase_ref_no left join vendor_master vm on vm.acct_head_code = d.supplier "
			+ " left join mlo_master mlo on mlo.mlo_code=d.supplier where d.company_code='C0001' and d.partyinvoice_no in (select partyinvoice_no from purchase_invoice_hdr) ";

	public static final String GET_REF_NO = "select ref_no from purchase_invoice_hdr_temp where invoice_no=?";

	public static final String GET_DOC_COUNT = "select count(*) from quotation_files where quotation_no=?";

	public static final String GET_DOCUMENT_LIST = "select file_name,file_path from quotation_files where quotation_no=?";
	
	public static String getFileList = " select file_name as filename,quotation_no invoiceno from quotation_files where quotation_no= ? ";
	
	public static final String getFileListForMSAClaim = " select file_name,file_path from unbudget_cost where agent_correction_id = ?";
	
	public static final String INSERT_QUOTATION_FILES = "insert into quotation_files(quotation_no,file_name,file_path)values(?,?,?)";
	
	public static final String getDocumentCount = "select count(*) from unbudget_cost uc \r\n" + 
			"inner join purchase_invoice_hdr_temp phd on phd.claim_id = uc.agent_correction_id::varchar where phd.invoice_no = ?";

	public static final String getClaimIdfromDPI = "select claim_id from purchase_invoice_hdr_temp where invoice_no = ?";
	
	public static final String getClaimIdfromDPI_PIN = "select claim_id from purchase_invoice_hdr where invoice_no = ?";
	
	public static final String sAddPurchaseInvoiceClaim = "INSERT INTO PURCHASE_INVOICE_HDR (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ " CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,REF_NO,CLAIM_ID,MSA_FLAG,local_amt_aed)  "
			+ " VALUES(?,to_date(?,'dd-mm-yy'),COALESCE(?,'-'), ?,to_date(?,'dd-mm-yy'),?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?,?,?,?,?)";

	public static final String getClaimIdfromDPICount = "select count(*) from purchase_invoice_hdr_temp where invoice_no = ?";
	
	public static final String getClaimIdfromDPICount_HDR = "select count(*) from purchase_invoice_hdr where invoice_no = ?";
	
	public static final String getDraftFileCount = "select count(*) from quotation_files where quotation_no = ?";
	
	public static final String getFileListForDraft = " select file_name,file_path from quotation_files where quotation_no = ?";
	
	public static final String deleteQuotationFiles = "delete from quotation_files where quotation_no=?";

	public static final String getClaimIdCheckPINTEMP = "select count(*) from purchase_invoice_hdr_temp where invoice_no = ? and null_or_empty(claim_id)=false";
	
    public static final String getClaimIdCheckPIN = "select count(*) from purchase_invoice_hdr where invoice_no = ? and null_or_empty(claim_id)=false";
    
    public static String FILE_UPLOAD_CHECK = "select count(*) from quotation_files where quotation_no = ?";

	public static String delete_Files = "delete from quotation_files where quotation_no = ? and file_name=?";
	
	public static String delete_Files1 = "delete from quotation_files where quotation_no = ?";

    
    public static final String getFileListPurchaseInvoiceList = " select file_name as filename,file_path as filepath from quotation_files where quotation_no = ? ";

	public static final String INSERT_FILES ="insert into quotation_files(quotation_no,file_name,file_path) values(?,?,?)";

	public static final String sGetSubGridAcctDtlDrpDwn1 = "SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and  acct_head_code not in('20020023','20020024','20020025','20020026','20020028')  ORDER BY  acct_head_code asc";

	public static final String sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI_Extra1 = " with a as( " + 
			"        SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for  " + 
			"        from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' " + 
			"        and  acct_head_code not in('20020023','20020024','20020025','20020026','20020028')  and acct_head_for='A'  " + 
			"   union " + 
			"        SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for " + 
			"        from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and  acct_head_code  in('50010002','50010005') " + 
			") " + 
			"select * from a ORDER BY  accountHeadCode asc ";

	public static final String sGetSubGridAcctDtlDrpDwn_OTHER_THAN_DUBAI1 = "SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate, acct_head_for  from ACCOUNT_HEAD_MASTER where acct_head_status = 'Y' and  acct_head_code not in('20020023','20020024','20020025','20020026','20020028')  and acct_head_for='A' ORDER BY  acct_head_code asc";

	public static final String UPDATE_TRADE_FLAG_TRANSACTION = " update purchase_invoice_hdr set trade_flag = true where invoice_no = ? ";
	
	public static final String UPDATE_TRADE_FLAG_LEDGER = " update general_ledger set trade_flag = true where particulars = ? ";

	public static final String getPinDetails = "select act_name,bc_amount,voyage from PURCHASE_INVOICE_DTL_TEMP where purchase_inv_no =?";
	
	public static final String GET_CHARGE_LIST = "select acct_head_code as id,TRIM(acct_head_name) as text from account_head_master";
	
	public static final String GET_Company_LIST = "select company_code,trim(company_name) as company_name from company_master";
	
	public static String getPOFileListForInvoice = "select file_name as filename, purchase_order_no as invoiceno from po_bunker_supplied_files where purchase_order_no = ?";
}
