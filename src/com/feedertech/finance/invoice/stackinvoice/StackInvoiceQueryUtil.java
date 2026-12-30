package com.feedertech.finance.invoice.stackinvoice;

public class StackInvoiceQueryUtil {

	public static String GET_PENDING_STACK_INVOICE = "select distinct s.stack_usage_id stackUsageId,cusid as mlo,PAYER_CURR_CODE currencyCode, CUST_NAME customer, s.SLOT, s.SUBSLOT, s.STACK,s.POL,s.POD,s.FPOD, "
			+ "		totalteus, s.CREATED_BY,get_payer_account(payer_code) payeraccountCode,sector_id ServiceCode,"
			+ "		 s.CREATED_dt,D20,D40,D45,M20,M40,M45,R20,R40,OOG20,OOG40,RI20,RI40,IMCO_20,IMCO_40,R20RATE,R40RATE, "
			+ "     D20RATE,D40RATE,D45RATE,M20RATE,M40RATE,M45RATE,OOG20RATE,OOG40RATE,RI20RATE,RI40RATE,IMCO_20RATE,IMCO_40RATE , "
			+ "    ( (D20*D20RATE)+(D40*D40RATE)+(D45*D45RATE)+(M20*M20RATE)+(M40*M40RATE)+(M45*M45RATE)+(R20*(R20RATE)) "
			+ "     +(R40*(R40RATE))+(OOG20*(oog20rate)) " 
			+ "     +(OOG40*(oog40rate))+(RI20*(RI20RATE)) "
			+ "     +(RI40*(RI40RATE+D40RATE))+(IMCO_20*(IMCO_20RATE)) "
			+ "     +(IMCO_40*(IMCO_40RATE))) AS REV,ex_voyage_name exvoyage,stack_cost_id,bl_no bl,case when bl_no is null or bl_no ='' then 'false' else 'true' end blRelated,get_payer_shortname(stackpayer_id) payername,reverseapproval ,stackusg_type as stackActivityType,activity_type as costActivityType, "
			+ "    (case when su.stack_usage_id is null then 'N' else 'Y' end) as flag,(select count(*) from trans_discharge_load tdl  where tdl.stack_usage_id=s.stack_usage_id) tdlCount,"
			+ " (  D20 + D40 +D45+M20+M40+M45+R20+R40+OOG20+OOG40+RI20+RI40+IMCO_20+IMCO_40 ) as stackCount "
			+ "     from VW_STACK_INVOICE s "
			+ " left join PAYER_MASTER p on p.payer_code=payer_id  left join voyage on voyage.voyage_id=ex_voyage_name "
			+ " left join  (select stack_usage_id,discharge_dt from stack_usage) su on su.stack_usage_id = s.stack_usage_id and su.discharge_dt::date <='31-Dec-2018' "
			+ " where s.stack_usage_id is not null and (  D20 + D40 +D45+M20+M40+M45+R20+R40+OOG20+OOG40+RI20+RI40+IMCO_20+IMCO_40 ) >0   and stackusg_type not in ('NOT LANDED CONTAINERS') and s.approved ='Y' ";

	public static String GETVESSELLIST = "select VESSEL_CODE || '-' ||VESSEL_NAME as text,VESSEL_CODE as id from vessel_master ";
	
	public static String UPDATE_STACK_INVOICE="UPDATE STACK_USAGE set STACK_INVOICE_ID=? ,STACK_COST_ID=? where stack_usage_id=?";

	public static String GETVOYAGELIST = "select VOYAGE_ID as text , VOYAGE_ID as id ,SECTOR_ID as ServiceName from voyage where vessel_id= ?";

	public static String EDITGENERALINVOICE = " select invoice_no as InvoiceNo , TO_CHAR(a.Invoice_dt,'DD-MM-YYYY') as InvoiceDate,a.CUSTOMER as CustomerName, a.MLO as MloName, "
			+ " b.CURRENCY_CODE as CurrencyName, a.exchange_rate as ExchangeRate, a.tues_20 as Unit20, a.tues_40 as Unit40, a.voyage_code as Voyage, "
			+ " a.vessel as VesselName,a.sector as ServiceName, a.BC_AMOUNT as TotalBCamount, a.TC_AMOUNT as TotalTCamount, a.pol as Pol, "
			+ " a.pod as Pod, a.subject as Subject, a.GI_COMPANY_CODE as CompanyCode,BLRELATED as BlRelated from generalinvoice_hdr a, currency_master b "
			+ " where a.currency = b.CURRENCY_CODE and invoice_no = ?";

	public static String ADDBL = "INSERT INTO GENERAL_INVOICE_BL values (?,?)";

	public static String GETEXCHANGERATE = "select currency as CustomerCode,currency_name as CustomerName,CURRENCY_CONVER_FROM as ExchangeRateFrom , CURRENCY_CONVER_TO as ExchangeRateTo ,CURRENCY_FRACTION fraction,value as currencyValue from currency_master c,exchange_rate_table e, mlo_master m where m.MLO_CURR_CODE=c.CURRENCY_CODE and c.CURRENCY_CODE=e.CURRENCY  and e.EX_DATE=to_date(?,'dd/mm/yyyy') and mlo_CODE=?";

	/*
	 * public static String GETBLLIST =
	 * "SELECT v.BL_NO as id,v.BL_NO as text, v.COMPANY_NAME as CustomerName , v.POL as Pol, v.POD as Pod, v.VOYAGE as Voyage, v.VESSEL as VesselName, v.SECTOR as ServiceName,v.MLO as MloCode,to_char(L.SAILING_DT,'dd/mm/yyyy') as sailingDate from VLIST_OF_BL_NOT_LINKED v JOIN bill_of_lading_hdr b  on b.bl_no=v.BL_NO  join LOADING_SUMMARY l on  b.loading_no=l.loading_id   where    V.VOYAGE = ?  and v.POL=? order by v.voyage,v.COMPANY_NAME,v.BL_NO"
	 * ;
	 */

	public static String GETBLLIST = "SELECT    BILL_OF_LADING_HDR.BL_NO as id,BILL_OF_LADING_HDR.BL_NO as text, BILL_OF_LADING_HDR.POL, "
			+ "BILL_OF_LADING_HDR.POD, BILL_OF_LADING_HDR.MLO,MLO_MASTER.MLO_NAME, BILL_OF_LADING_HDR.VOYAGE, "
			+ "VOYAGE.VESSEL_ID AS VESSEL,SECTOR_MASTER.SECTOR_NAME AS SECTOR, VOYAGE.SECTOR_ID " + "FROM   BILL_OF_LADING_HDR INNER JOIN "
			+ "MLO_MASTER ON BILL_OF_LADING_HDR.MLO = MLO_MASTER.MLO_CODE INNER JOIN "
			+ "VOYAGE ON BILL_OF_LADING_HDR.VOYAGE = VOYAGE.VOYAGE_ID INNER JOIN " + "SECTOR_MASTER ON VOYAGE.SECTOR_ID = SECTOR_MASTER.SECTOR_CODE "
			+ "where   BILL_OF_LADING_HDR.VOYAGE = ?  and BILL_OF_LADING_HDR.POL =? AND BILL_OF_LADING_HDR.MLO=?";

	public static String GETGENERALINVOICELIST = ""
			+ "select * from (SELECT k.INVOICE_NO as InvoiceNo,(select creditnote_no from creditnote_temp_hdr where CREDITNOTE_INVOICE_NO=k.INVOICE_NO limit 1) creditnotenumber,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate, "
			+ "		  GET_COMPANY_NAME(CUSTOMER) as CustomerName,  PM.PAYER_NAME as MloName, "
			+ "		  k.BLRELATED as BlRelated,k.GI_COMPANY_CODE as CompanyCode, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, "
			+ "		  ur.is_view as urIsView,(select case when reversal_approved_by is not null and reversal_approved_by <>'' then 'Y' else 'N' end  from stack_usage where stack_invoice_id=INVOICE_NO) reverseapproval,k.subject as Subject,true as chkvoyage   FROM GENERALINVOICE_HDR k "
			+ "		  LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE where form_code = ? and user_id = ? and INVOICE_NO like 'GSU%' and  date_part('year', Invoice_dt) = date_part('year', CURRENT_DATE) order by CREATED_DT asc) a order by invoiceno desc";
	
	

	public static String GETGENERALINVOICEVIEWLIST = ""
			+ "select * from (SELECT k.INVOICE_NO as InvoiceNo,(select creditnote_no from creditnote_temp_hdr where CREDITNOTE_INVOICE_NO=k.INVOICE_NO limit 1) creditnotenumber,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate, "
			+ "		  GET_COMPANY_NAME(CUSTOMER) as CustomerName,  PM.PAYER_NAME as MloName, "
			+ "		  k.BLRELATED as BlRelated,k.GI_COMPANY_CODE as CompanyCode, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, "
			+ "		  ur.is_view as urIsView,(select case when reversal_approved_by is not null and reversal_approved_by <>'' then 'Y' else 'N' end  from stack_usage where stack_invoice_id=INVOICE_NO) reverseapproval,k.subject as Subject,true as chkvoyage   FROM GENERALINVOICE_HDR k "
			+ "		  LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE where form_code = ? and user_id = ? and INVOICE_NO like 'GSU%' order by CREATED_DT desc) a";

	public static String GET_Stackinvoice ="select invoice_no as id,invoice_no as text from GENERALINVOICE_HDR";
	
	public static String GETGENERALINVOICESEARCHLIST=""
			+ "select * from (SELECT k.INVOICE_NO as InvoiceNo,(select creditnote_no from creditnote_temp_hdr where CREDITNOTE_INVOICE_NO=k.INVOICE_NO limit 1) creditnotenumber,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate, "
			+ "		  GET_COMPANY_NAME(CUSTOMER) as CustomerName,  PM.PAYER_NAME as MloName, "
			+ "		  k.BLRELATED as BlRelated,k.GI_COMPANY_CODE as CompanyCode, ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, "
			+ "		  ur.is_view as urIsView,(select case when reversal_approved_by is not null and reversal_approved_by <>'' then 'Y' else 'N' end  from stack_usage where stack_invoice_id=INVOICE_NO) reverseapproval,k.subject as Subject,true as chkvoyage   FROM GENERALINVOICE_HDR k "
			+ "		  LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE where form_code = ? and user_id = ? and k.INVOICE_NO=?  and INVOICE_NO like 'GSU%' order by CREATED_DT desc) a";
	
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

	public static String GET_GENERAL_INVOICE_NO = //" SELECT CASE WHEN MAX(invoice_no) IS NULL THEN ?  ELSE  ? ||      (max(to_number(substr(invoice_no,7),'999999999999'))+1) END As INVOICE_NO FROM generalinvoice_hdr   where invoice_no like ?";

"select case when null_or_empty(max(subString(invoice_no,length(?)+1,20)),0) ='0' then ? else ?||lpad(cast(null_or_empty(max(subString(invoice_no,length(?)+1,20)),0)::integer+1 as text),5,'0') end as INVOICE_NO from generalinvoice_hdr where invoice_no like ?";


	public static String SAVE_GENERAL_INVOICE_HDR = "Insert into GeneralInvoice_hdr  (INVOICE_NO,INVOICE_DT,BLRELATED,CUSTOMER,SUBJECT,CURRENCY,EXCHANGE_RATE,VOYAGE_CODE,SECTOR,TUES_20,TUES_40,BC_AMOUNT,TC_AMOUNT,MLO,VESSEL,POL,POD,GI_COMPANY_CODE,QUOTATION_NO,CREATED_BY,CREATED_DT,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,mode) "
			+ "values (?,TO_DATE(?,'DD-MM-YY'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?) ";

	public static String SAVE_GENERAL_INVOICE_DTL = "insert into GeneralInvoice_dtl (INVOICE_NO,SL_NO,PARTICULARS,DESCRIPTION,BC_AMOUNT,TC_AMOUNT,SUB_ACCOUNT_CODE,vessel,sector,voyage,EMPLOYEE,PORT,PORT_SEQUENCE,DEPARTMENT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COST_CENTER,COMPANY,QUANTITY_GO,QUANTITY_FO)values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String VIEWUPDATEBL = "select bl_no from GENERAL_INVOICE_BL where invoice_no = ?";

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

	public static final String UPDATE_GENERAL_INVOICE_HDR = "UPDATE GENERALINVOICE_HDR SET INVOICE_DT=TO_DATE(?,'DD/MM/YYYY'), BLRELATED=?, CUSTOMER=?, "
			+ "SUBJECT=?,CURRENCY=?,EXCHANGE_RATE=?,VOYAGE_CODE=?,SECTOR=?,TUES_20=?,TUES_40=?, "
			+ "BC_AMOUNT=?,TC_AMOUNT=?,MLO=?,VESSEL=?,POL=?,POD=?,GI_COMPANY_CODE=?,QUOTATION_NO=?,MODIFIED_BY=?,MODIFIED_DT=now() "
			+ "WHERE INVOICE_NO=?";

	public static final String DELETE_GENERAL_INVOICE_DTL = "DELETE GENERALINVOICE_DTL WHERE INVOICE_NO=? ";

	public static final String DELETE_GENERAL_INVOICE_HDR = "DELETE GENERALINVOICE_HDR WHERE INVOICE_NO=? ";

	public static final String DELETE_GENERAL_INVOICE_BL = "DELETE GENERAL_INVOICE_BL WHERE INVOICE_NO=? ";

	public static final String DELETE_GI_GENERAL_LEDGER_ENTRY = "delete from general_ledger where particulars = ? ";

	public static final String GET_ACCOUNT_HEAD_WITH_MLO_CODE = "select ACCT_HEAD_CODE from vbusiness_associate where COMPANY_CODE = ? ";

	public static final String GET_GENERAL_INVOICE_HDR_VIEW = "select invoice_no as invoiceNo, TO_CHAR(genhdr.Invoice_dt,'DD/MM/YYYY') as invoiceDate, "
			+ "Genhdr.CUSTOMER as customerCode, mlo.MLO_NAME customerName, payer.PAYER_ADDRESS customerAddress, "
			+ "payer.payer_Off_Tel_Num customerPhoneNo, payer.payer_Fax_Num customerFaxNo, "
			+ "payer.payer_Email customerEmail, Genhdr.MLO as mloCode, payer.PAYER_NAME as mloName, curr.CURRENCY_CODE as currencyName, Genhdr.exchange_rate as exchangeRate, "
			+ "Genhdr.tues_20 as unit20, Genhdr.tues_40 as unit40, "
			+ "Genhdr.voyage_code as voyage,Genhdr.vessel as vesselCode, vess.vessel_name as vesselName,Genhdr.sector as serviceName, Genhdr.BC_AMOUNT as totalBCamount, "
			+ "Genhdr.TC_AMOUNT as totalTCamount, Genhdr.pol, Genhdr.pod, Genhdr.subject as subject, "
			+ "Genhdr.GI_COMPANY_CODE as companyCode, comp.company_name companyName, Comp.Address companyAddress, "
			+ "Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency,Comp.country as location, "
			+ "BLRELATED as blRelated, emp_name as invoiceCreatedUser "
			+ "from generalinvoice_hdr genhdr "
			+ "LEFT JOIN currency_master curr on Curr.Currency_Code = Genhdr.Currency "
			+ "LEFT JOIN MLO_MASTER mlo on Mlo.Mlo_Code = Genhdr.Customer "
			+ "LEFT JOIN PAYER_MASTER payer on payer.acct_head_code = Genhdr.MLO "
			+ "LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code = Genhdr.GI_COMPANY_CODE "
			+ "LEFT JOIN employee_master emp on emp.emp_id = genhdr.created_by "
			+ " LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = Genhdr.vessel " + "where Genhdr.currency = curr.CURRENCY_CODE and invoice_no =?";

	public static final String GET_GENERAL_INVOICE_DTL_VIEW = "SELECT SL_NO as slNo, PARTICULARS as accountHead, ahm.acct_head_name accountHeadName, DESCRIPTION as narration, "
			+ "BC_AMOUNT as bcAmount, TC_AMOUNT as tcAmount, VESSEL as vesselCode,vess.Vessel_Name as vesselName, VOYAGE as voyageCode ,SECTOR as sectorCode, serv.Sector_Name sectorName, "
			+ "sg.Sub_group_Acct_Code as subGroupCode, sg.sub_group_acct_name subGroupName, "
			+ "SUB_ACCOUNT_CODE as subAccountCode,  COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') || COALESCE(payer.payer_name,'') as subAccountName, "
			+ "EMPLOYEE as employeeCode, PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ "DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ "QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
			+ "DEPARTMENT as departmentCode FROM generalinvoice_dtl gidtl "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS "
			+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "left join mlo_master mlo on mlo.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "left join Vendor_Master vend on Vend.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "LEFT JOIN PAYER_MASTER payer on payer.ACCT_HEAD_CODE = gidtl.Sub_Account_Code "
			+ "LEFT JOIN VESSEL_MASTER vess on vess.vessel_code = gidtl.Vessel "
			+ "LEFT JOIN Voyage  on Voyage.VOYAGE_ID = gidtl.Voyage "
			+ "LEFT JOIN Sector_Master serv on serv.Sector_Code = gidtl.SECTOR " + "where invoice_no=? order by SL_NO asc";

	public static final String GET_GENERAL_INVOICE_DTL_TOTAL = "select coalesce(sum(TC_AMOUNT),0) as TC_AMOUNT,coalesce(sum(BC_AMOUNT),0)as BC_AMOUNT from generalinvoice_dtl where INVOICE_NO =?";
	public static final String GETUSERMAILID = "select email_id from employee_master where email_id is not null and emp_id = ? ";

	public static final String GETPAYERMAILID = "select PAYER_FINANCE_EMAIL from payer_master where PAYER_FINANCE_EMAIL is not null and  acct_head_code = ?";

	public static final String getDetailListFromSingleInv = " SELECT ROWNUM as slNo, SUR_NO as accountHead,USD as bcAmount, LOCAL as tcAmount,SUBTITLE as narration "
			+ " FROM VW_INVOICE_QTY_DESC WHERE INVOICE_NO =(SELECT INVOICE_NO FROM SINGLEINVOICE_BL_DTL WHERE BL_NO=?)";
	
	public static final String CHECK_DUPLICATION="select count(*) from generalinvoice_hdr where created_by=? and bc_amount=? and tc_amount=? and invoice_dt=to_date(?,'dd/mm/YYYY') and mlo=?  and voyage_code=? and customer=? and pol=? and pod=? and SUBJECT=?";
	public static final String GET_YEAR = "select to_char(current_date,'YY')";// from generalinvoice_hdr where INVOICE_NO =?";

}
