package com.feedertech.finance.invoice.lpo;

public class LpoQueryUtil {

	public static final String sGetSupplierList = "select ACCT_HEAD_CODE as id, "
			+ "CASE WHEN ACCT_HEAD_CODE IS NOT NULL THEN  ACCT_HEAD_CODE || '-' || VENDOR_NAME ELSE VENDOR_NAME END as text from vendor_master union "
			+ "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE || '-' ||MLO_NAME as text from MLO_MASTER WHERE RELATED_PARTY='Y' ";

	// public static final String sGetPurchaseNo =
	// "select purchase_order_no purchaseOrderNo,purchase_order_no
	// id,purchase_order_no text from po_bunker_supplied where purchase_order_no
	// Not in (select Purchase_no from PURCHASE_INVOICE_HDR where purchase_no is
	// not null) AND ROWNUM <100 ";

	public static final String sGetPurchaseNoEdit = "select purchase_order_no purchaseOrderNo,purchase_order_no as id,purchase_order_no as text from po_bunker_supplied  limit 100 ";

	public static String sCompanyDropDown = "select company_code as id, company_name as text,location as company from company_master";

	public static String GET_LPO_HDR = "select lpo_no lpoNo,to_char(lpo_date,'dd/mm/yyyy') lpoDate,currency currency,  exchange_rate exgRate,description description,"
			+ " supplier supplier,  amount_usd bcAmount,amount_local tcAmount,  company_code company,REF_NO as refNo from lpo_hdr where lpo_no=?";

	public static final String GET_LPO_STATUS = "select COALESCE(reverse_lpo,'N') as Reverselpo from lpo_hdr WHERE lpo_no =?";
	
	public static String GET_LPO_HDR_REVERSE = "select lpo_no lpoNo,to_char(lpo_date,'dd/mm/yyyy') lpoDate,currency currency,  exchange_rate exchangeRate,description description,"
			+ " supplier supplier,  amount_usd bcAmount,amount_local tcAmount,  company_code company,REF_NO as refNo from lpo_hdr where lpo_no=? and REVERSE_LPO is null";

	public static String GET_LPO_DTL = "select ACCT_NAME as accountHeadCode,ACCT_DETAILS as shortDetail,CURRENCY as currency,EXCHANGE_RATE as exchangeRate,AMOUNT_USD as bcAmount ,"
			+ " AMOUNT_LOCAL as tcAmount, VESSEL as vesselCode,VOYAGE as voyageCode ,SECTOR as sectorCode,SUBGROUP_CODE as subGrpCode ,SL_NO as siNo ,"
			+ " SUB_ACCOUNT_CODE as subAccountCode,EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,LOCATION as countryCode,"
			+ " CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode,COMPANY as companyCode,"
			+ " COST_CENTER as costCenter, QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence ,"
			+ " DEPARTMENT as departmentCode from LPO_DTL where LPO_NO= ? order by SL_NO ";

	public static String sUpdateLpo = "UPDATE LPO_HDR SET lpo_date = to_date(? ,'dd-mm-yyyy'),SUPPLIER=?,CURRENCY=?,EXCHANGE_RATE=?,DESCRIPTION=?,"
			+ " AMOUNT_USD=?, AMOUNT_LOCAL=?,MODIFIED_BY=?,  MODIFIED_DATE=now(),COMPANY_CODE=? WHERE LPO_NO=?";

	public static String GET_CURRENCY_LIST = " select CURRENCY_CODE as id,CURRENCY_CODE || '-' || CURRENCY_NAME as text from currency_master ";

	public static String deleteLedger = "Delete from  general_ledger where PARTICULARS=?";

	public static final String getRefNo = "select ref_no from lpo_hdr where lpo_no=?";

	// public static String UPDATE_JVNO_PURCHASE_INV_HDR =
	// " UPDATE PURCHASE_INVOICE_HDR SET JV_NO = ? WHERE INVOICE_NO=? ";

	public static final String sGetSupplierCurrRate = "select VENDOR_CURR_CODE currency,COALESCE(vendor_exg_rate,1.0) exgRate,currency_default currDefault,currency_conver_from fromCurr, currency_conver_to toCur,Currency_fraction currFraction from vendor_master, Currency_master where currency_code = VENDOR_CURR_CODE and VENDOR_CODE=?";

	public static final String sGetPurchaseCurrRate = "select c.currency_code currency,b.exchange_rate exgRate,c.currency_conver_from fromCurr,c.currency_conver_to toCur,Currency_fraction currFraction from PO_BUNKER_SUPPLIED a, vbusiness_associate b, Currency_master c where b.company_code=a.SUPPLIER_ID and c.currency_code = b.currency and a.purchase_order_no =?";

	public static final String sGetVoyageList = "SELECT VOYAGE_ID id,VOYAGE_ID text,VOYAGE_ID voyageCode,VESSEL_ID vesselCode,SECTOR_ID sectorCode FROM VOYAGE order by voyage_id";

	public static final String subGroupType = "select distinct type from SUB_GROUP_ACCT_MASTER";

	public static final String newSubGroupB = "select sub_group_acct_code,sub_group_acct_name from SUB_GROUP_ACCT_MASTER where type = ? and sub_group_acct_code not in 'A0301' ";

	public static final String subGroupBuisness = "select distinct Acct_head_code subGroupAccountCode,company_name companyName,currency currency, exchange_rate exchangeRate, currency_conver_from fromCurr,currency_conver_to toCur, Currency_fraction currFraction from vbusiness_associate, currency_master where currency=currency_code";

	public static final String sGetVesselList = "select Vessel_code id,vessel_name text,Vessel_code vesselCode,vessel_name vesselName from vessel_master order by vessel_name ASC";

	public static final String sGetSectorList = "select sector_code id,sector_name text,sector_code sectorCode,sector_name sectorName from SECTOR_MASTER order by sector_name";

	// public static final String sAddLpo =
	// "INSERT INTO PURCHASE_INVOICE_HDR (INVOICE_NO,
	// INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
	// +
	// " CREATED_BY,
	// CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE)
	// "
	// +
	// " VALUES(?,to_date(?,'dd-mm-yy'),?,
	// ?,to_date(?,'dd-mm-yy'),?,?,'C01',now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?)";
	
	public static final String GET_LPOnumber="select distinct lpo_no as id,lpo_no astext from lpo_hdr";

	public static final String sAddLpo = "insert into lpo_hdr(lpo_no,lpo_date,supplier, currency,Exchange_Rate,description,amount_local,amount_usd,company_code,"
			+ " created_by,created_date,main_account_code,sub_group_code,REF_NO) values(?,to_date(?,'dd/mm/yyyy'),?,?,?,?,?,?,?,?,now(),?,?,?)";

	// public static final String sAddLpoDetail =
	// "INSERT INTO PURCHASE_INVOICE_DTL (PURCHASE_INV_NO, ACT_NAME,SHT_DETAILS,
	// EXCHANGE_RATE,"
	// + " CURRENCY, AMOUNT_LC," +
	// " TC_AMOUNT,VESSEL,VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO) VALUES(" +
	// " 'PIN000SAM1',:acctName, :shortDetail,:exgRate,:currency," +
	// " :amount,:amountUsd,:vesselCode,:voyageCode,:service,'A0101',1)";

	public static final String sGetSubGroupAccountList = "SELECT SUB_GROUP_ACCT_CODE id, SUB_GROUP_ACCT_NAME text FROM SUB_GROUP_ACCT_MASTER ORDER BY SUB_GROUP_ACCT_NAME asc";

	public static final String sGetSubGridAcctDtlDrpDwn = "SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate from ACCOUNT_HEAD_MASTER where  acct_head_code not in('20020023','20020024','20020025','20020026','20020028') ORDER BY  acct_head_name asc";

	public static final String sGetSubGrpAcctDtlDrpDwn = "SELECT acct_head_code accountHeadCode,acct_head_name accountHeadName,acct_currency currency,acct_exchange_rate exchangeRate from ACCOUNT_HEAD_MASTER  where subgroup_acct_code = ? ORDER BY  acct_head_name asc";

	public static final String sGetLpoHdrList = " select d.lpo_no as  lpoNo,to_char(d.lpo_date,'dd/mm/yyyy') as lpoDate,d.currency as currency,d.exchange_rate as exgRate,d.description as description,"
			+ "d.supplier as supplier, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView,"
			+ "COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') as supplierName,d.amount_usd as bcAmount,d.amount_local as tcAmount,"
			+ " d.company_code company from lpo_hdr d  left join  vendor_master vm on vm.ACCT_HEAD_CODE = d.supplier "
			+ " left join mlo_master mlo on mlo.ACCT_HEAD_CODE=d.supplier  left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code "
			+ " where  form_code = ? and user_id = ? ORDER BY lpo_no DESC";
	
	public static final String sGetLpoHdrSearchList="select distinct d.lpo_no as  lpoNo,to_char(d.lpo_date,'dd/mm/yyyy') as lpoDate,d.currency as currency,d.exchange_rate as exgRate,d.description as description,"
			+ "d.supplier as supplier, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView,"
			+ "COALESCE(vm.vendor_name,'')||COALESCE(mlo.mlo_name,'') as supplierName,d.amount_usd as bcAmount,d.amount_local as tcAmount,"
			+ " d.company_code company from lpo_hdr d  left join  vendor_master vm on vm.ACCT_HEAD_CODE = d.supplier "
			+ " left join mlo_master mlo on mlo.ACCT_HEAD_CODE=d.supplier  left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = d.company_code "
			+ " where  form_code = ? and user_id = ? and lpo_no=? ORDER BY lpo_no DESC";

	public static final String deleteLpoDtl = "delete from LPO_DTL where lpo_no=?";

	public static final String deleteLpoHdr = "delete from LPO_HDR where lpo_no=?";

	public static final String sGetLpoDtlList = "select ACCT_NAME,ACCT_DETAILS,CURRENCY,EXCHANGE_RATE,AMOUNT_USD,AMOUNT_LOCAL,VESSEL,VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO,"
			+ " SUB_ACCOUNT_CODE from LPO_DTL where LPO_NO=?";

	// public static final String SAVE_PURCHASE_INVOICE_DTL =
	// " INSERT INTO
	// PURCHASE_INVOICE_DTL(PURCHASE_INV_NO,ACT_NAME,SHT_DETAILS,CURRENCY,EXCHANGE_RATE,BC_AMOUNT
	// ,TC_AMOUNT,DEPARTMENT,VESSEL, "
	// +
	// " VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE
	// ,PORT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER, "
	// +
	// " QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE) values
	// (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	public static final String SAVE_LPO_DTL = "INSERT INTO lpo_dtl(LPO_NO,ACCT_NAME,ACCT_DETAILS,CURRENCY,EXCHANGE_RATE,amount_usd ,"
			+ "amount_local,DEPARTMENT,VESSEL, VOYAGE,SECTOR,SUBGROUP_CODE,SL_NO,SUB_ACCOUNT_CODE,EMPLOYEE ,PORT,AGENT,LOCATION,"
			+ "CUSTOMER,SUPPLIER,DESIGNATION,COMPANY,COST_CENTER,  QUANTITY_GO,QUANTITY_FO,PORT_SEQUENCE,REF_NO,ASSET_CODE) "
			+ " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String sGetSubAcctList = " select * from ((select mlo_code as id,mlo_name as text from MLO_MASTER  limit 100) "
			+ " union (select vendor_code as id,vendor_name as text from VENDOR_MASTER  limit 100)) aa order by text asc";

	// public static final String sGenerateLpoNo =
	// "select ? || nvl(lpad(to_char(max(to_number(substr(LPO_NO,6)))+1),
	// decode(length(to_char(max(to_number(substr(LPO_NO,6)))+1)),1,5,2,5,3,5,4,5,5,5,
	// length(to_char(max(to_number(substr(LPO_NO,6)))+1))),'0'),'00001') as
	// PIN_NO from LPO_HDR where LPO_NO like ?";
	public static final String sGenerateLpoNo = " SELECT CASE WHEN MAX(lpo_no) IS NULL THEN ?||'00001' ELSE rpad(MAX(lpo_no),6,?)||" 
			+"lpad(cast(cast((SUBSTRING(MAX(lpo_no),6)) as int)+1 as text),4,'0') END AS lpo_no " 
			+" FROM lpo_hdr where lpo_no like ?";

	public static final String sGetRelatedPartyCurrRate = "select MLO_CURR_CODE as currencyCode,MLO_EXG_RATE as exchangeRate from MLO_MASTER WHERE MLO_CODE=?";

	public static final String getCompanyLocation = "select cm.location,cm.company_code from  company_master cm join employee_master em on cm.company_code=em.company_code where em.emp_id =?";

	public static final String GET_LPO_HDR_FOR_PRINT = "  select lpo_no lpoNo,to_char(lpo.lpo_date,'dd/mm/yyyy') lpoDate,lpo.currency currency,  lpo.exchange_rate exchangeRate, "
			+ "lpo.description description,  lpo.supplier supplier, supp.vendor_name as supplierName, lpo.amount_usd totalBCamount, "
			+ "lpo.amount_local totalTCamount,  "
			+ "lpo.company_code companyCode,comp.company_name companyName, comp.Address companyAddress, Comp.Location as companyLocation, "
			+ "Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency "
			+ " from lpo_hdr lpo "
			+ "LEFT JOIN VENDOR_MASTER supp on Supp.acct_head_code = lpo.supplier "
			+ "LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = lpo.COMPANY_CODE " + " where lpo_no=?";

	public static final String GET_LPO_DTL_FOR_PRINT = "select lpodtl.ACCT_NAME as accountHeadCode,Ahm.Acct_Head_Name accountHeadName, ACCT_DETAILS as shortDetail, "
			+ "lpodtl.CURRENCY as currency,lpodtl.EXCHANGE_RATE as exchangeRate,lpodtl.AMOUNT_USD as bcAmount , "
			+ "lpodtl.AMOUNT_LOCAL as tcAmount, VESSEL as vesselCode,VOYAGE as voyageCode, COALESCE(vess.Vessel_Name,'') as vesselName, "
			+ "SECTOR as sectorCode,COALESCE(sect.Sector_Name,'') AS sectorName, "
			+ "SUBGROUP_CODE as subGrpCode, sg.sub_group_acct_name subGroupName, SL_NO as siNo , CM.SHORT_NAME as companyName, "
			+ "SUB_ACCOUNT_CODE as subAccountCode,  COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(SM.NAME,'') as subAccountName, "
			+ "EMPLOYEE as employeeCode,PORT as portCode,AGENT as agentCode,lpodtl.LOCATION as countryCode, "
			+ "CUSTOMER as customerCode,SUPPLIER as supplierCode,DESIGNATION as designationCode,lpodtl.COMPANY as companyCode, "
			+ "COST_CENTER as costCenter, QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
			+ "lpodtl.DEPARTMENT as departmentCode "
			+ "from LPO_DTL lpodtl "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm on Ahm.Acct_Head_Code = lpodtl.ACCT_NAME "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = lpodtl.SUBGROUP_CODE "
			+ "LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE =lpodtl.Sub_Account_Code "
			+ "left join mlo_master mlo on mlo.acct_head_code = lpodtl.Sub_Account_Code "
			+ "left join Vendor_Master vend on Vend.acct_head_code = lpodtl.Sub_Account_Code "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = lpodtl.Vessel "
			+ "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE = lpodtl.COMPANY "
			+ "LEFT JOIN Voyage  on Voyage.VOYAGE_ID = lpodtl.Voyage "
			+ "LEFT JOIN Sector_Master sect on sect.Sector_Code = lpodtl.SECTOR  where LPO_NO=? order by SL_NO asc";

	public static final String REVERSED_LPO_NO = "select LPO_NO as id,LPO_NO as text from lpo_hdr where (REVERSE_LPO is null or REVERSE_LPO!='Y')  order by LPO_NO";
	public static final String UPDATE_REVERSE_LPO = "update lpo_hdr set REVERSE_LPO='Y',ACTUAL_LPO_NO=? where LPO_NO=?";
	
	public static final String LPO_INTER_CMPNY = "select ins_inter_company_entries_for_lpo(?)";
}
