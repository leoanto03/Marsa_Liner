package com.feedertech.finance.transaction.approvals.charterOutApproval;

public class CharterOutApprovalQueryUtil {
	
	public static String GETINVOICELIST = "select distinct * from (SELECT k.INVOICE_NO as InvoiceNo,TO_CHAR(k.Invoice_dt,'DD-MM-YYYY') as InvoiceDate, "
			+ "			    GET_COMPANY_NAME(CUSTOMER) as CustomerName,  payer.PAYER_NAME as MloName, "
			+ "			    k.BLRELATED as BlRelated,k.vessel as VesselCode,k.voyage_code as voyage,k.GI_COMPANY_CODE as CompanyCode,  ur.is_delete as urIsDelete, ur.is_modify as urIsEdit, ur.is_print as urIsPrint, ur.is_view as urIsView FROM Charterout_approval_hdr k "
			+ "			    LEFT JOIN MLO_MASTER mlo on Mlo.Mlo_Code =  k.Customer LEFT JOIN PAYER_MASTER payer on payer.acct_head_code = k.MLO left join VIEW_USER_RIGHTS_FOR_LIST ur on ur.company_code = k.GI_COMPANY_CODE   where form_code = ? and user_id = ?  and STATUS is null order by CREATED_DT desc) TEMP";	
	
	public static String GET_INV_LOCATION = "select country as location from company_master where company_code = ?";
	
/*	public static String GET_INVOICE_NO = "SELECT CASE WHEN MAX(invoice_no) IS NULL THEN ? ELSE rpad(MAX(invoice_no),?,?)|| "
			+ " lpad(cast(cast((SUBSTRING(MAX(invoice_no),?)) as int)+1 as text),3,'0') END AS invoice_no "
			+ " FROM Charterout_approval_hdr where invoice_no like ?";*/
	
	public static String GET_INVOICE_NO = "SELECT CASE WHEN MAX(invoice_no) IS NULL  THEN 'CHA0001' ELSE rpad(MAX(invoice_no),3,'CHA')|| lpad(cast(cast((SUBSTRING(MAX(invoice_no),4)) as int)+1  as text),4,'0') END FROM Charterout_approval_hdr";
	

	public static String SAVE_INVOICE_HDR = "Insert into Charterout_approval_hdr (INVOICE_NO,INVOICE_DT,BLRELATED,CUSTOMER,SUBJECT,CURRENCY,EXCHANGE_RATE,VOYAGE_CODE,SECTOR,TUES_20,TUES_40,BC_AMOUNT,TC_AMOUNT,MLO,VESSEL,POL,POD,GI_COMPANY_CODE,QUOTATION_NO,CREATED_BY,CREATED_DT,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE) "
			+ "values (?,TO_DATE(?,'DD-MM-YY'),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?) ";
	
	
	public static String SAVE_INVOICE_DTL = "insert into Charterout_approval_dtl (INVOICE_NO,SL_NO,PARTICULARS,DESCRIPTION,BC_AMOUNT,TC_AMOUNT,SUB_ACCOUNT_CODE,vessel,sector,voyage,EMPLOYEE,PORT,PORT_SEQUENCE,DEPARTMENT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COST_CENTER,COMPANY,QUANTITY_GO,QUANTITY_FO)values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static final String GET_INVOICE_HDR_VIEW = "select  ownhdr.invoice_no as invoiceNo, TO_CHAR( ownhdr.Invoice_dt,'DD/MM/YYYY') as invoiceDate, "
			+ "			   			    ownhdr.CUSTOMER as customerCode, mlo.MLO_NAME customerName, mlo.mlo_address customerAddress, "
			+ "			   			   mlo.mlo_Off_Tel_Num customerPhoneNo, mlo.mlo_Fax_Num customerFaxNo, "
			+ "			   			   mlo.mlo_Email customerEmail,  ownhdr.MLO as mloCode, payer.PAYER_NAME as mloName, curr.CURRENCY_CODE as currencyName,  ownhdr.exchange_rate as exchangeRate, "
			+ "			   			   COALESCE( ownhdr.tues_20,'0') as unit20, COALESCE( ownhdr.tues_40,'0') as unit40, "
			+ "			   			    ownhdr.voyage_code as voyage, ownhdr.vessel as vesselCode, coalesce(vess.vessel_name,'') as vesselName, ownhdr.sector as serviceName,   COALESCE( ownhdr.BC_AMOUNT,'0') as totalBCamount, "
			+ "			   			     COALESCE( ownhdr.TC_AMOUNT,'0') as totalTCamount,  ownhdr.pol,  ownhdr.pod,  ownhdr.subject as subject, "
			+ "			   			    ownhdr.GI_COMPANY_CODE as companyCode, comp.company_name companyName, Comp.Address companyAddress, "
			+ "			   			   Comp.Ph_No companyPhoneNo, Comp.Fax_No companyFaxNo, Comp.email companyEmail,comp.currency companyCurrency,Comp.country as location, "
			+ "			   			   BLRELATED as blRelated,  emp_name as invoiceCreatedUser      from Charterout_approval_hdr  ownhdr "
			+ "			   			   LEFT JOIN currency_master curr on Curr.Currency_Code =  ownhdr.Currency "
			+ "			   			   LEFT JOIN MLO_MASTER mlo on Mlo.Mlo_Code =  ownhdr.Customer LEFT JOIN PAYER_MASTER payer on payer.acct_head_code = ownhdr.MLO "
			+ "			   			   LEFT JOIN COMPANY_MASTER comp on Comp.Company_Code =  ownhdr.GI_COMPANY_CODE "
			+ "			   			   LEFT JOIN employee_master emp on emp.emp_id =  ownhdr.created_by "
			+ "			   			   LEFT JOIN VESSEL_MASTER vess on vess.vessel_code =  ownhdr.vessel "
			+ "			   			   where  ownhdr.currency = curr.CURRENCY_CODE and  ownhdr.invoice_no =?";
	
	public static final String GET_INVOICE_DTL_VIEW = "SELECT SL_NO as slNo, PARTICULARS as accountHead, ahm.acct_head_name accountHeadName, DESCRIPTION as narration, "
			+ "			   			      COALESCE(BC_AMOUNT ,'0') as bcAmount,    COALESCE(TC_AMOUNT,'0') as tcAmount, VESSEL as vesselCode,COALESCE(vess.Vessel_Name,'') as vesselName, VOYAGE as voyageCode ,SECTOR as sectorCode, serv.Sector_Name sectorName, "
			+ "			   			   sg.Sub_group_Acct_Code as subGroupCode, sg.sub_group_acct_name subGroupName, "
			+ "			   			   SUB_ACCOUNT_CODE as subAccountCode,  COALESCE(mlo.mlo_name,'') || COALESCE(vend.vendor_name,'') as subAccountName, "
			+ "			   			   EMPLOYEE as employeeCode, PORT as portCode,AGENT as agentCode,LOCATION as countryCode, CUSTOMER as customerCode,SUPPLIER as supplierCode, "
			+ "			   			   DESIGNATION as designationCode,COMPANY as companyCode,COST_CENTER as costCenter, "
			+ "			   			   QUANTITY_GO as quantityGO,QUANTITY_FO as quantityFO,PORT_SEQUENCE as portSequence , "
			+ "			   			   DEPARTMENT as departmentCode FROM Charterout_approval_dtl  owndtl      LEFT JOIN ACCOUNT_HEAD_MASTER ahm on ahm.acct_head_code = PARTICULARS "
			+ "			   			   LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = Ahm.Subgroup_Acct_Code "
			+ "			   			   left join mlo_master mlo on mlo.ACCT_HEAD_CODE =  owndtl.Sub_Account_Code "
			+ "			   			   left join Vendor_Master vend on Vend.ACCT_HEAD_CODE =  owndtl.Sub_Account_Code "
			+ "			   			   LEFT JOIN VESSEL_MASTER vess on vess.vessel_code =  owndtl.Vessel      LEFT JOIN Voyage  on Voyage.VOYAGE_ID =  owndtl.Voyage "
			+ "			   			   LEFT JOIN Sector_Master serv on serv.Sector_Code =  owndtl.SECTOR      where invoice_no=? order by SL_NO asc";
	
	public static final String GET_INVOICE_STACK_USAGE_DTL_VIEW = "select voyage_name as voyage, customer as mloname, pol,pod, case when designation='MT' then 'MT' Else 'FULL' END  as containerType, "+
			"container_no as containerNO, size_type as slotsize, total_Weight weight,imco,reefer_set_temp as refer, remarks "+
			"from stack_usage,trans_discharge_load where  stack_usage.stack_usage_id=trans_discharge_load.stack_usage_id and stack_invoice_id = ? ";
	
	public static final String GET_INVOICE_DTL_TOTAL="select COALESCE(sum(TC_AMOUNT),0.0) as TC_AMOUNT,COALESCE(sum(BC_AMOUNT),0.0)as BC_AMOUNT from Charterout_approval_dtl where INVOICE_NO =?";
	
	public static final String slotmessage_hdr = "SELECT VOYAGE_NO as voyage,mlo_name as mloname ,POL,POD,CONTR_TYPE as containerType,CONTAINER_NO as containerNO,SLOT_SIZE as slotsize,round(WEIGHT::numeric, 2) as weight,IMCO as imco,REFER as refer,remarks FROM INV_Container_dtls where ";

	public static final String GETPAYERMAILID = "select PAYER_FINANCE_EMAIL from payer_master where PAYER_FINANCE_EMAIL is not null and  acct_head_code = ?";
	
	
	public static final String InsertGeneralInvoiceHdr= " Insert into invoice_owner_hdr (INVOICE_NO,INVOICE_DT,BLRELATED,CUSTOMER,SUBJECT,CURRENCY,EXCHANGE_RATE,VOYAGE_CODE,SECTOR,TUES_20,TUES_40,BC_AMOUNT,TC_AMOUNT,MLO,VESSEL,POL,POD,GI_COMPANY_CODE,QUOTATION_NO,CREATED_BY,CREATED_DT,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE) "+
       " select ? INVOICE_NO,INVOICE_DT,BLRELATED,CUSTOMER,SUBJECT,CURRENCY,EXCHANGE_RATE,VOYAGE_CODE,SECTOR,TUES_20,TUES_40,BC_AMOUNT,TC_AMOUNT,MLO,VESSEL,POL,POD,GI_COMPANY_CODE,QUOTATION_NO,?,now()::date,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE from Charterout_approval_hdr where invoice_no= ? ";

 public static final String InsertGeneralInvoiceDtl= " insert into invoice_owner_dtl (INVOICE_NO,SL_NO,PARTICULARS,DESCRIPTION,BC_AMOUNT,TC_AMOUNT,SUB_ACCOUNT_CODE,vessel,sector,voyage,EMPLOYEE,PORT,PORT_SEQUENCE,DEPARTMENT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COST_CENTER,COMPANY,QUANTITY_GO,QUANTITY_FO) "+
		 " select ? INVOICE_NO,SL_NO,PARTICULARS,DESCRIPTION,BC_AMOUNT,TC_AMOUNT,SUB_ACCOUNT_CODE,vessel,sector,voyage,EMPLOYEE,PORT,PORT_SEQUENCE,DEPARTMENT,AGENT,LOCATION,CUSTOMER,SUPPLIER,DESIGNATION,COST_CENTER,COMPANY,QUANTITY_GO,QUANTITY_FO from charterout_approval_dtl where invoice_no =? ";

 
 public static final String InsertJournalVoucherHdr= " insert into journalvoucher_hdr (journal_no,journal_date,journal_narration,journal_created_by,journal_created_dt,journal_company_code,ref_no) "+
   " select  ? journal_no,now()::date journal_date, SUBJECT as journal_narration , ?,now()::date as journal_created_dt,'C0002' as journal_company_code,? as ref_no from Charterout_approval_hdr where invoice_no= ? ";
 
 
 public static final String InsertJournalVoucherDtl =" INSERT INTO journalvoucher_dtl(journal_no, journal_account_head, journal_currency, journal_exchange_rate, journal_debit, journal_credit, journal_narration,sub_group_code, journal_debitusd, journal_creditusd, sl_no,  sub_account_code,company,  ref_no) "+
   " select  ? journal_no,'10080001'as journal_account_head, currency,exchange_rate as journal_exchange_rate,tc_amount as journal_debit, "+
   " 0 as journal_credit,subject as journal_narration,'1008' as sub_group_code ,bc_amount as journal_debitusd,0 as journal_creditusd,1 as sl_no,  "+
   " get_cust_Code_account_head(customer),'C0002' as company, ? as ref_no  from Charterout_approval_hdr where invoice_no= ? "+
   " union all  "+
   " select  ? journal_no,particulars as journal_account_head,'USD' currency,1 as journal_exchange_rate,0 as journal_debit, "+
   " tc_amount as journal_credit,description as journal_narration,substring(particulars,1,4) as sub_group_code ,0 as journal_debitusd,bc_amount as journal_creditusd,row_number() over()+1 as sl_no,  "+
   " null,'C0002' as company,? as ref_no  from Charterout_approval_dtl where invoice_no= ? ";
 
 public static final String updateStatus =" update Charterout_approval_hdr set status=? ,jv_no=?,gi_no=? where invoice_no= ? ";
 
 public static final String getSubject =" select subject  from Charterout_approval_hdr where invoice_no= ?";
 
}