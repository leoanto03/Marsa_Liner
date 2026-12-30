package com.feedertech.finance.invoice.provisionalinvoice;

public class ProvisionalInvoiceQueryUtil {

	public static String GETVESSELLIST = "select VESSEL_CODE || '-' ||VESSEL_NAME as text,VESSEL_CODE as id from vessel_master ";

	public static String GETVOYAGELIST = "select VOYAGE_ID as text , VOYAGE_ID as id ,SECTOR_ID as ServiceName from voyage where vessel_id= ?";

	public static String EDITGENERALINVOICE = " select invoice_no as InvoiceNo , TO_CHAR(a.Invoice_dt,'DD-MM-YYYY') as InvoiceDate,a.CUSTOMER as CustomerName, a.MLO as MloName, "
			+ " b.CURRENCY_CODE as CurrencyName, a.exchange_rate as ExchangeRate, a.tues_20 as Unit20, a.tues_40 as Unit40, a.voyage_code as Voyage, "
			+ " a.vessel as VesselName,a.sector as ServiceName, a.BC_AMOUNT as TotalBCamount, a.TC_AMOUNT as TotalTCamount, a.pol as Pol, "
			+ " a.pod as Pod, a.subject as Subject, a.GI_COMPANY_CODE as CompanyCode,BLRELATED as BlRelated from generalinvoice_hdr a, currency_master b "
			+ " where a.currency = b.CURRENCY_CODE and invoice_no = ?";

	public static String ADDBL = "INSERT INTO PROVISIONAL_INVOICE_BL values (?,?)";

	public static String GETEXCHANGERATE = "select currency as CustomerCode,currency_name as CustomerName,CURRENCY_CONVER_FROM as ExchangeRateFrom , CURRENCY_CONVER_TO as ExchangeRateTo ,CURRENCY_FRACTION fraction,value as currencyValue from currency_master c,exchange_rate_table e, mlo_master m where m.MLO_CURR_CODE=c.CURRENCY_CODE and c.CURRENCY_CODE=e.CURRENCY  and e.EX_DATE=to_date(?,'dd/mm/yyyy') and mlo_CODE=?";

	/*public static String GETBLLIST = "SELECT v.BL_NO as id,v.BL_NO as text, v.COMPANY_NAME as CustomerName , v.POL as Pol, v.POD as Pod, v.VOYAGE as Voyage, v.VESSEL as VesselName, v.SECTOR as ServiceName,v.MLO as MloCode,to_char(L.SAILING_DT,'dd/mm/yyyy') as sailingDate from VLIST_OF_BL_NOT_LINKED v JOIN bill_of_lading_hdr b  on b.bl_no=v.BL_NO  join LOADING_SUMMARY l on  b.loading_no=l.loading_id   where    V.VOYAGE = ?  and v.POL=? order by v.voyage,v.COMPANY_NAME,v.BL_NO";*/
	
	public static String GETBLLIST="SELECT    BILL_OF_LADING_HDR.BL_NO as id,BILL_OF_LADING_HDR.BL_NO as text, BILL_OF_LADING_HDR.POL, "
			+ "BILL_OF_LADING_HDR.POD, BILL_OF_LADING_HDR.MLO,MLO_MASTER.MLO_NAME, BILL_OF_LADING_HDR.VOYAGE, "
			+ "VOYAGE.VESSEL_ID AS VESSEL,SECTOR_MASTER.SECTOR_NAME AS SECTOR, VOYAGE.SECTOR_ID "
			+ "FROM   BILL_OF_LADING_HDR INNER JOIN "
			+ "MLO_MASTER ON BILL_OF_LADING_HDR.MLO = MLO_MASTER.MLO_CODE INNER JOIN "
			+ "VOYAGE ON BILL_OF_LADING_HDR.VOYAGE = VOYAGE.VOYAGE_ID INNER JOIN "
			+ "SECTOR_MASTER ON VOYAGE.SECTOR_ID = SECTOR_MASTER.SECTOR_CODE "
			+ "where   BILL_OF_LADING_HDR.VOYAGE = ?  and BILL_OF_LADING_HDR.POL =? AND BILL_OF_LADING_HDR.MLO=?";

	public static String GET_PROVISIONAL_INVOICE_LIST = "select * from (SELECT k.INVOICE_NO as InvoiceNo,TO_CHAR(k.Invoice_dt,'DD/MM/YYYY') as InvoiceDate,"
			+ " GET_COMPANY_NAME(CUSTOMER) as CustomerName,  PM.PAYER_NAME as MloName,"
			+ " k.BLRELATED as BlRelated,k.COMPANY_CODE as CompanyCode, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView FROM PROVISIONAL_INVOICE_HDR k"
			+ " LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.COMPANY_CODE where form_code = ? and user_id = ? order by CREATED_DT desc)";

	public static String GETCUSTOMERLIST = "select MLO_CODE as id,mlo_short_name ||'-'|| mlo_name as text,COALESCE(MLO_CURR_CODE,'USD') as CurrencyCode,COALESCE(MLO_EXG_RATE,1.0) as ExchangeRate from mlo_master order by text";

	public static String GETMLOLIST = "SELECT  ACCT_HEAD_CODE as id,PAYER_NAME as text,PAYER_CURR_CODE as currencyCode,"
			+ " PAYER_EXG_RATE as ExchangeRate,Payer_address as payerAddress,port_code as pol,pod   FROM "
			+ "	(SELECT PA.ACCT_HEAD_CODE , PA.PAYER_NAME,PA.PAYER_CURR_CODE,PA.PAYER_EXG_RATE,Payer_address,s.port_code,s.pod "
			+ " FROM PAYER_MASTER PA " + "	JOIN MLO_MASTER_DTL S ON S.PAYER_ID = PA.PAYER_CODE  AND S.MLO_CODE= ? ) ";
	
	public static String GETMLOLISTBYPOL = "SELECT  ACCT_HEAD_CODE as id,PAYER_NAME as text,PAYER_CURR_CODE as currencyCode,"
			+ " PAYER_EXG_RATE as ExchangeRate,Payer_address as payerAddress,port_code as pol,pod   FROM "
			+ "	(SELECT PA.ACCT_HEAD_CODE , PA.PAYER_NAME,PA.PAYER_CURR_CODE,PA.PAYER_EXG_RATE,Payer_address,s.port_code,s.pod "
			+ " FROM PAYER_MASTER PA " + "	JOIN MLO_MASTER_DTL S ON S.PAYER_ID = PA.PAYER_CODE  AND S.MLO_CODE= ? ) WHERE port_code=? ";

	public static String GETVESSELVOYAGELIST = "SELECT distinct VOYAGE_ID as text,VOYAGE_ID as id,VESSEL_ID as VesselCode,vessel_name as VesselName, SECTOR_NAME as ServiceName,  SECTOR_ID as ServiceCode from voyage_pol_pod_seq, vessel_master    where vessel_code = VESSEL_ID and rownum < 100";

	public static String GETPORTLIST = "select distinct from_port_id as text, from_port_id as id" + " from voyage_port,port_master where"
			+ " from_port_id = port_code and voyage_id = ?";

	public static String GETACCOUNTHEADLIST = "select acct_head_code ||  ' - ' || acct_head_name as text, to_char(acct_head_code) as id"
			+ " from account_head_master  order by acct_head_name ASC";

	public static String GET_GENERAL_INV_LOCATION = "select country as location from company_master where company_code = ?";

	public static String GET_PROVISIONAL_INVOICE_NO = "Select ? || nvl(lpad(to_char(max(to_number(substr(invoice_no,?)))+1),"
			+ " decode(length(to_char(max(to_number(substr(invoice_no,?)))+1)),1,4,2,4,3,4,4,4, "
			+ " length(to_char(max(to_number(substr(invoice_no,?)))+1))),'0'),'0001') "
			+ "  as Invoice_no from PROVISIONAL_INVOICE_HDR	where invoice_no like ?  and " + " INVOICE_DT > TO_DATE('01/01/2008','DD/MM/YYYY')";

	public static String SAVE_PROVISIONAL_INVOICE_HDR = "Insert into PROVISIONAL_INVOICE_HDR (INVOICE_NO,INVOICE_DT,BLRELATED,CUSTOMER,SUBJECT,CURRENCY,EXCHANGE_RATE,VOYAGE_CODE,SECTOR,TUES_20,TUES_40,BC_AMOUNT,TC_AMOUNT,MLO,VESSEL,POL,POD,COMPANY_CODE,QUOTATION_NO,CREATED_BY,CREATED_DT,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE) "
			+ "values (?,TO_DATE(?,'DD-MM-YY'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,sysdate,?,?) ";

	public static String SAVE_PROVISIONAL_INVOICE_DTL = "insert into PROVISIONAL_INVOICE_DTL (INVOICE_NO,SL_NO,PARTICULARS,DESCRIPTION,BC_AMOUNT,TC_AMOUNT,SUB_ACCOUNT_CODE,vessel,sector,voyage,EMPLOYEE,PORT,PORT_SEQUENCE,DEPARTMENT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COST_CENTER,COMPANY,QUANTITY_GO,QUANTITY_FO)values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String VIEWUPDATEBL = "select bl_no from PROVISIONAL_INVOICE_BL where invoice_no = ?";

	public static String getGeneralInvoiceDetailList = " SELECT SL_NO as slNo, PARTICULARS as accountHead, DESCRIPTION as narration, BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, "
			+ " VESSEL as vesselCode,VOYAGE as voyageCode ,SECTOR as sectorCode, "
			+ " SUB_ACCOUNT_CODE as subGrpCode ,SL_NO as siNo , SUB_ACCOUNT_CODE as subAccountCode,EMPLOYEE as employeeCode, "
			+ " PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ " DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ " QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
			+ " DEPARTMENT as departmentCode FROM generalinvoice_dtl where invoice_no=? order by siNo asc ";

	public static String GETCOMPANYUSERLIST = "select CU.COMPANY_CODE as id,CM.COMPANY_NAME as text,IS_PRIMARY as baseCompany "
			+ " from COMPANY_USER CU left join COMPANY_MASTER CM on CM.COMPANY_CODE = CU.COMPANY_CODE " + " WHERE USER_ID=?";

	public static String GET_COMPANY_CURRENCY = "select CURRENCY from COMPANY_MASTER WHERE COMPANY_CODE=?";

	public static final String UPDATE_PROVISIONAL_INVOICE_HDR = "UPDATE GENERALINVOICE_HDR SET INVOICE_DT=TO_DATE(?,'DD/MM/YYYY'), BLRELATED=?, CUSTOMER=?, "
			+ "SUBJECT=?,CURRENCY=?,EXCHANGE_RATE=?,VOYAGE_CODE=?,SECTOR=?,TUES_20=?,TUES_40=?, "
			+ "BC_AMOUNT=?,TC_AMOUNT=?,MLO=?,VESSEL=?,POL=?,POD=?,GI_COMPANY_CODE=?,QUOTATION_NO=?,MODIFIED_BY=?,MODIFIED_DT=SYSDATE "
			+ "WHERE INVOICE_NO=?";

	public static final String DELETE_PROVISIONAL_INVOICE_DTL = "DELETE PROVISIONAL_INVOICE_DTL WHERE INVOICE_NO=? ";

	public static final String DELETE_PROVISIONAL_INVOICE_HDR = "DELETE PROVISIONAL_INVOICE_HDR WHERE INVOICE_NO=? ";

	public static final String DELETE_PROVISIONAL_INVOICE_BL = "DELETE PROVISIONAL_INVOICE_BL WHERE INVOICE_NO=? ";

	public static final String DELETE_GI_GENERAL_LEDGER_ENTRY = "delete from general_ledger where particulars = ? ";

	public static final String GET_ACCOUNT_HEAD_WITH_MLO_CODE = "select ACCT_HEAD_CODE from vbusiness_associate where COMPANY_CODE = ? ";

	public static final String GET_PROVISIONAL_INVOICE_HDR_VIEW = "select invoice_no as invoiceNo, TO_CHAR(prihdr.Invoice_dt,'DD/MM/YYYY') as invoiceDate, "
			+ "prihdr.CUSTOMER as customerCode, mlo.MLO_NAME customerName, payer.PAYER_ADDRESS customerAddress, "
			+ "payer.payer_Off_Tel_Num customerPhoneNo, payer.payer_Fax_Num customerFaxNo, "
			+ "payer.payer_Email customerEmail, prihdr.MLO as mloCode, payer.PAYER_NAME as mloName, curr.CURRENCY_CODE as currencyName, prihdr.exchange_rate as exchangeRate, "
			+ "prihdr.tues_20 as unit20, prihdr.tues_40 as unit40, "
			+ "prihdr.voyage_code as voyage,prihdr.vessel as vesselCode, vess.vessel_name as vesselName,prihdr.sector as serviceName, prihdr.BC_AMOUNT as totalBCamount, "
			+ "prihdr.TC_AMOUNT as totalTCamount, prihdr.pol, prihdr.pod, prihdr.subject as subject, "
			+ "prihdr.COMPANY_CODE as companyCode, comp.company_name companyName, Comp.Address companyAddress, "
			+ "Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency,Comp.country as location, "
			+ "BLRELATED as blRelated, emp_name as invoiceCreatedUser " + "from PROVISIONAL_INVOICE_HDR prihdr "
			+ "LEFT JOIN currency_master curr on Curr.Currency_Code = prihdr.Currency "
			+ "LEFT JOIN MLO_MASTER mlo on Mlo.Mlo_Code = prihdr.Customer " + "LEFT JOIN PAYER_MASTER payer on payer.acct_head_code = prihdr.MLO "
			+ "LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = prihdr.COMPANY_CODE "
			+ "LEFT JOIN employee_master emp on emp.emp_id = prihdr.created_by "
			+" LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = prihdr.vessel "
			+ "where prihdr.currency = curr.CURRENCY_CODE and invoice_no =?";

	public static final String GET_PROVISIONAL_INVOICE_DTL_VIEW = "SELECT SL_NO as slNo, PARTICULARS as accountHead, ahm.acct_head_name accountHeadName, DESCRIPTION as narration, "
			+ "BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, VESSEL as vesselCode,vess.Vessel_Name as vesselName, VOYAGE as voyageCode ,SECTOR as sectorCode, serv.Sector_Name sectorName, "
			+ "sg.Sub_group_Acct_Code as subGroupCode, sg.sub_group_acct_name subGroupName, "
			+ "SUB_ACCOUNT_CODE as subAccountCode,  COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName, "
			+ "EMPLOYEE as employeeCode, PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ "DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
			+ "DEPARTMENT as departmentCode FROM PROVISIONAL_INVOICE_DTL pridtl " + "LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = pridtl.Sub_Account_Code "
			+ "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = pridtl.Sub_Account_Code "
			+ "LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = pridtl.Sub_Account_Code "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = pridtl.Vessel " + "LEFT JOIN Voyage  on Voyage.VOYAGE_ID = pridtl.Voyage "
			+ "LEFT JOIN Sector_Master serv on serv.Sector_Code = pridtl.SECTOR " + "where invoice_no=? order by SL_NO asc";

	public static final String GETUSERMAILID = "select email_id from employee_master where email_id is not null and emp_id = ? ";

	public static final String GETPAYERMAILID = "select PAYER_FINANCE_EMAIL from payer_master where PAYER_FINANCE_EMAIL is not null and  acct_head_code = ?";

	public static final String getDetailListFromSingleInv = " SELECT ROWNUM as slNo, SUR_NO as accountHead,USD as bcAmount, LOCAL as tcAmount,SUBTITLE as narration "
			+ " FROM VW_INVOICE_QTY_DESC WHERE INVOICE_NO =(SELECT INVOICE_NO FROM SIN_BL_DTL WHERE BL_NO=?)";



}
