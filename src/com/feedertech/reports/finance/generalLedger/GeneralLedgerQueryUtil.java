package com.feedertech.reports.finance.generalLedger;

public class GeneralLedgerQueryUtil {



	public static String GET_GENERAL_LEDGER_LIST_SG_LEVEL = "select GL.SUB_GROUP_CODE as subGroupCode,SG.SUB_GROUP_ACCT_NAME as subGroupName, "
			+ "SUM(COALESCE(LOCAL_DEBIT,0)) as tcDebit, SUM(COALESCE(LOCAL_CREDIT,0)) as tcCredit, "
			+ "SUM(COALESCE(DEBIT,0)) as bcDebit, SUM(COALESCE(CREDIT,0)) as bcCredit, "
			+ "(SUM(COALESCE(DEBIT,0))- SUM(COALESCE(CREDIT,0))) as currentBalance, "
			+ "(SUM(COALESCE(LOCAL_DEBIT,0))- SUM(COALESCE(LOCAL_CREDIT,0))) as currentTCBalance from GENERAL_LEDGER GL "
			+ "LEFT JOIN SUB_GROUP_ACCT_MASTER SG ON SG.SUB_GROUP_ACCT_CODE = GL.SUB_GROUP_CODE "
			+ "WHERE LEDGER_DT::date BETWEEN  TO_DATE(?,'DD/MM/YYYY') AND TO_DATE(?,'DD/MM/YYYY')  ";

	
	public static String GET_GENERAL_LEDGER_OP ="select acct_head_code as accountHeadCode,acct_head_name as accountHeadName,openingbalancebc as openingBalance, "
			+ " totalbcdebit as totalBCDebit,totalbcdebit as totalBCDebit,totalbccredit as totalBCCredit, "
			+ " closingbalancebc as closingBalance,openingbalancetc as openingBalanceTC,closingbalancetc as closingBalanceTC " ;
			
	
	public static String GET_GENERAL_LEDGER_LIST_AH_LEVEL = " select GL.ACCOUNT_HEAD as accountHeadCode,AH.ACCT_HEAD_NAME as accountHeadName,"
			+ "SUM(COALESCE(LOCAL_DEBIT,0)) as tcDebit, SUM(COALESCE(LOCAL_CREDIT,0)) as tcCredit, SUM(COALESCE(DEBIT,0)) as bcDebit,"
			+ " SUM(COALESCE(CREDIT,0)) as bcCredit,(SUM(COALESCE(DEBIT,0)) - SUM(COALESCE(CREDIT,0))) as currentBalance,"
			+ "(SUM(COALESCE(DEBIT,0))- SUM(COALESCE(CREDIT,0))) as currentTCBalance from GENERAL_LEDGER GL "
			+ " LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE = GL.ACCOUNT_HEAD WHERE trim(GL.SUB_GROUP_CODE)=? "
			+ " AND LEDGER_DT::date BETWEEN TO_DATE(?,'DD/MM/YYYY') AND TO_DATE(?,'DD/MM/YYYY') ";

	public static String GET_GENERAL_LEDGER_LIST_TRANSACTION_LEVEL = "with inv_jv as ( "
			   +" select voucher_no, jv_no from  cashbank_receipt_hdr where jv_no is not null union "
			   +" select voucher_no, jv_no from  cashbank_pay_hdr where jv_no is not null union "
			   +" select invoice_no, jv_no from  purchase_invoice_hdr where jv_no is not null union "
			   +" select pur_creditnote_no, jv_no  from purchase_creditnote_hdr where jv_no is not null "
			+ ") "
			+" Select TO_CHAR(LEDGER_DT,'DD-MM-YYYY') as ledgerDate,ledger_no ledgerNo,PARTICULARS as transactionNo,coalesce(lpo.description,'') || coalesce(GENERAL_LEDGER.narration , '') as narration,CURRENCY_CODE as currency,CONVERSION_RATE as exchangeRate, "
			+ " SUB_ACCOUNT_CODE as subAccountCode,PARTY_INV_NO as partyInvoiceNo,COALESCE(MLO.MLO_NAME,'')||COALESCE(VM.VENDOR_NAME,'')||COALESCE(PM.PAYER_NAME,'')||COALESCE(SM.NAME,'') as subAccountName, "
			+ " SUM(COALESCE(LOCAL_DEBIT,0)) as tcDebit,SUM(COALESCE(LOCAL_CREDIT,0)) as tcCredit,SUM(COALESCE(DEBIT,0)) as bcDebit, "
			+ " SUM(COALESCE(CREDIT,0)) as bcCredit,COALESCE(allocation_status,'') as allocationStatus,COALESCE(allocated_to,'') as allocatedTo from GENERAL_LEDGER " + " LEFT JOIN MLO_MASTER MLO ON MLO.ACCT_HEAD_CODE =  SUB_ACCOUNT_CODE "
			+ " LEFT JOIN VENDOR_MASTER VM on VM.ACCT_HEAD_CODE = SUB_ACCOUNT_CODE "
			+ " LEFT JOIN PAYER_MASTER PM on PM.ACCT_HEAD_CODE = SUB_ACCOUNT_CODE " + " LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE = SUB_ACCOUNT_CODE "
			+" left join lpo_hdr lpo on lpo.lpo_no=GENERAL_LEDGER.particulars "
			+" left outer join inv_jv on Particulars = jv_no "
			+ " where trim(ACCOUNT_HEAD) =? AND LEDGER_DT::date BETWEEN TO_DATE(?,'DD/MM/YYYY') AND TO_DATE(?,'DD/MM/YYYY')  ";

	/*public static String GET_SUB_LEDGER_REPORT = "select PARTICULARS as transactionNo,TO_CHAR(LEDGER_DT,'DD-MM-YYYY') as transactionDate,LEDGER_DT as ledgerDate,COALESCE(GENERAL_LEDGER.VESSEL_CODE,'') as vesselCode, "
			+ "COALESCE(GENERAL_LEDGER.VOYAGE_CODE,'') as voyageCode,CURRENCY_CODE as currency,CONVERSION_RATE as exchangeRate,PARTY_INV_NO as partyInvoiceNo,GENERAL_LEDGER.SUB_ACCOUNT_CODE as subAccountCode, "
			+ "AH.ACCT_HEAD_CODE || '-' ||AH.ACCT_HEAD_NAME as accountHeadName, "
			+ "COALESCE(MLO.MLO_NAME,'')||COALESCE(VM.VENDOR_NAME,'')||COALESCE(PM.PAYER_NAME,'')|| COALESCE(SM.NAME,'') as subAccountName, "
			+ "coalesce(lpo.description,'') || coalesce(GENERAL_LEDGER.NARRATION , '') as narration,COALESCE(LOCAL_DEBIT,0.0) as tcDebit,COALESCE(DEBIT,0.0) as bcDebit,COALESCE(LOCAL_CREDIT,0.0) as tcCredit,COALESCE(CREDIT,0.0) as bcCredit, "
			+ "GENERAL_LEDGER.COMPANY_CODE as company,vessel_code as vesselCode,GENERAL_LEDGER.voyage_code as voyageCode,sector_code as sectorCode, "
			+ "get_empname(COALESCE(GH.created_by,'')||COALESCE(PHC.created_by,'') || COALESCE(SI.created_by,'')||COALESCE(CN.created_by,'')|| "
			+ "COALESCE(DN.created_by,'')||COALESCE(PIN.created_by,'')||COALESCE(CBP.created_by,'')|| COALESCE(CBR.created_by,'')|| "
			+ "COALESCE(PCN.pur_created_by,'')|| COALESCE(JV.journal_created_by,'') || COALESCE(LPO.created_by,'') || COALESCE(vpa.created_by,'')) as createdBy "
			+ "from GENERAL_LEDGER  LEFT JOIN MLO_MASTER MLO ON MLO.ACCT_HEAD_CODE =  GENERAL_LEDGER.SUB_ACCOUNT_CODE "
			+ "LEFT JOIN VENDOR_MASTER VM on VM.ACCT_HEAD_CODE = GENERAL_LEDGER.SUB_ACCOUNT_CODE "
			+ "LEFT JOIN PAYER_MASTER PM on PM.ACCT_HEAD_CODE = GENERAL_LEDGER.SUB_ACCOUNT_CODE "
			+ "LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE = GENERAL_LEDGER.SUB_ACCOUNT_CODE "
			+ "LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE=GENERAL_LEDGER.ACCOUNT_HEAD "
			+ "LEFT JOIN generalinvoice_hdr GH on GH.INVOICE_NO = GENERAL_LEDGER.PARTICULARS "
			+ "LEFT JOIN phc_invoice_hdr PHC on PHC.INVOICE_NO = GENERAL_LEDGER.PARTICULARS "
			+ "LEFT JOIN singleinvoice_hdr SI on SI.INVOICE_NO = GENERAL_LEDGER.PARTICULARS "
			+ "LEFT JOIN creditnote_hdr CN on CN.creditnote_no  = GENERAL_LEDGER.PARTICULARS "
			+ "LEFT JOIN debitnote_hdr DN on DN.debitnote_no  = GENERAL_LEDGER.PARTICULARS "
			+ "LEFT JOIN purchase_invoice_hdr PIN on PIN.invoice_no = GENERAL_LEDGER.PARTICULARS "
			+ "LEFT JOIN cashbank_pay_hdr CBP on CBP.voucher_no= GENERAL_LEDGER.PARTICULARS "
			+ "LEFT JOIN cashbank_receipt_hdr CBR on CBR.voucher_no= GENERAL_LEDGER.PARTICULARS "
			+ "LEFT JOIN purchase_creditnote_hdr PCN on PCN.pur_creditnote_no =GENERAL_LEDGER.PARTICULARS "
			+ "LEFT JOIN journalvoucher_hdr JV on JV.journal_no =GENERAL_LEDGER.PARTICULARS "
			+ "LEFT JOIN lpo_hdr lpo on lpo.lpo_no =GENERAL_LEDGER.PARTICULARS "
			+ "LEFT JOIN voyage_provi_alloc vpa on vpa.invoice_no =GENERAL_LEDGER.PARTICULARS "
			+ "WHERE GENERAL_LEDGER.SUB_ACCOUNT_CODE =? AND GENERAL_LEDGER.LEDGER_DT between TO_DATE(?,'DD-MM-YYYY') and TO_DATE(?,'DD-MM-YYYY') " ;*/
	
	
	//Execel Export By Account Head
	
	public static String excelByAcctHead = "select * from vw_gl_report(?,?,?,?,?,?) ";
	
	public static String excelByAcctHead_rp = "select * from vw_gl_report_rp(?,?,?,?,?,?) ";

	public static String excelByAcctHead_Myra = "select * from vw_gl_report_Myra(?,?,?,?,?,?) ";
	
	public static String excelByAcctHead_Myra_rp = "select * from vw_gl_report_Myra_rp(?,?,?,?,?,?) ";

	
	public static String excelByAcctHead_only = "select * from vw_gl_report(?,?,?,?,?,null)";
	
	public static String excelByAcctHead_sub = "select *,duedt dueDate,allocatedto,'' as status  from vw_gl_report_sub(?,?,?,?,?,?)";
	
	public static String subLedger_Allocated_old = "select *,duedt dueDate,'Allocated' as status  from vw_gl_report_sub(?,?,?,?,?,?)  where not null_or_empty(allocatedto2) or (not null_or_empty(allocatedto)  or (transactionno  like '%BP%' or transactionno  like '%CP%' or transactionno  like '%JV%' or transactionno like '%PCN%') )";
	public static String subLedger_Allocated = "select *,duedt dueDate,'Allocated' as status  from vw_subledger_consolidated_report(?,?,?,?,?,?)  where (not null_or_empty(allocatedto2) or ( not null_or_empty(allocatedto)  "
			 + " or (transactionno  like '%BP%' or transactionno  like '%CP%' or transactionno  like '%JV%' or transactionno like '%PCN%') )) and  dateformat<=to_date(?,'dd/mm/yyyy') ";
	public static String subLedger_UnAllocated = "select *,duedt dueDate,'Un Allocated' as status from vw_subledger_consolidated_report(?,?,?,?,?,?)"

			+ "where (null_or_empty(allocatedto) or  null_or_empty(allocatedto2) ) and null_or_empty(allocatedto2) "
  + "or (transactionno not like '%BP%' and transactionno not  like '%CP%' "
 + " and transactionno not like '%JV%' and transactionno not like '%PCN%'  and not null_or_empty(allocatedto) and not null_or_empty(allocatedto2) and dateformat>to_date(?,'dd/mm/yyyy')) ";
	

//accpunt head excel
	public static String GET_CONSOLIDATED_LEDGER_LIST = "select  row_number() OVER (ORDER BY GL.LEDGER_NO) as slNo,GL.Company_code companyCode, short_name companyName, GL.ACCOUNT_HEAD as accountHeadCode,AH.ACCT_HEAD_NAME as accountHeadName, GL.SUB_ACCOUNT_CODE as subAccountCode, "
			+ "COALESCE(MLO.MLO_NAME,'')||COALESCE(VM.VENDOR_NAME,'')||COALESCE(PM.PAYER_NAME,'')|| "
			+ "COALESCE(SM.NAME,'') as subAccountName,Particulars transactionNo,TO_CHAR(ledger_dt,'DD-MM-YYYY') as transactionDate,TO_DATE(ledger_dt::varchar,'YYYY-MM-DD') as transactionDateFormat,coalesce(lpo.description,'') || coalesce(GL.NARRATION , '') as narration, GL.Currency_code currency, GL.Conversion_Rate exchangeRate,PARTY_INV_NO as partyInvoiceNo, "
			+ "COALESCE(LOCAL_DEBIT,0) tcDebit,COALESCE(LOCAL_CREDIT,0) tcCredit, COALESCE(DEBIT,0) as bcDebit, COALESCE(CREDIT,0) as bcCredit , "
			+ "get_empname(COALESCE(GH.created_by,'')||COALESCE(PHC.created_by,'') || COALESCE(SI.created_by,'')||COALESCE(CN.created_by,'')|| "
			+ "COALESCE(DN.created_by,'')||COALESCE(PIN.created_by,'')||COALESCE(CBP.created_by,'')|| COALESCE(CBR.created_by,'')|| "
			+ "COALESCE(PCN.pur_created_by,'')|| COALESCE(JV.journal_created_by,'') || COALESCE(LPO.created_by,'') || COALESCE(vpa.created_by,'')) as createdBy,GL.Voyage_code as voyageCode,GL.vessel_code as vesselCode, GL.sector_code as sectorCode, COALESCE(allocation_status,'') as allocationStatus,COALESCE(allocated_to,'') as allocatedTo "
			+ "from GENERAL_LEDGER GL   LEFT JOIN ACCOUNT_HEAD_MASTER AH ON AH.ACCT_HEAD_CODE = GL.ACCOUNT_HEAD "
			+ "LEFT JOIN MLO_MASTER MLO ON MLO.ACCT_HEAD_CODE =  SUB_ACCOUNT_CODE "
			+ "LEFT JOIN VENDOR_MASTER VM on VM.ACCT_HEAD_CODE = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN PAYER_MASTER PM on PM.ACCT_HEAD_CODE = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN STAFF_MASTER SM ON SM.ACCT_CODE = SUB_ACCOUNT_CODE "
			+ "LEFT JOIN COMPANY_MASTER comp on comp.company_code = GL.Company_Code "
			+ "LEFT JOIN generalinvoice_hdr GH on GH.INVOICE_NO = GL.PARTICULARS "
			+ "LEFT JOIN phc_invoice_hdr PHC on PHC.INVOICE_NO = GL.PARTICULARS "
			+ "LEFT JOIN singleinvoice_hdr SI on SI.INVOICE_NO = GL.PARTICULARS "
			+ "LEFT JOIN creditnote_hdr CN on CN.creditnote_no  = GL.PARTICULARS "
			+ "LEFT JOIN debitnote_hdr DN on DN.debitnote_no  = GL.PARTICULARS "
			+ "LEFT JOIN purchase_invoice_hdr PIN on PIN.invoice_no = GL.PARTICULARS "
			+ "LEFT JOIN cashbank_pay_hdr CBP on CBP.voucher_no= GL.PARTICULARS "
			+ "LEFT JOIN cashbank_receipt_hdr CBR on CBR.voucher_no= GL.PARTICULARS "
			+ "LEFT JOIN purchase_creditnote_hdr PCN on PCN.pur_creditnote_no =GL.PARTICULARS "
			+ "LEFT JOIN journalvoucher_hdr JV on JV.journal_no =GL.PARTICULARS "
			+ "LEFT JOIN lpo_hdr lpo on lpo.lpo_no =GL.PARTICULARS "
			+ "LEFT JOIN voyage_provi_alloc vpa on vpa.invoice_no =GL.PARTICULARS "
			+ "WHERE GL.LEDGER_DT BETWEEN TO_DATE(?,'DD-MM-YYYY') AND TO_DATE(?,'DD-MM-YYYY') ";

	public static String GET_GRP_LIST="select GROUP_HEAD_ID ||'0' as id,GROUP_HEAD_NAME as text from GROUP_HEAD_MASTER";
	
	public static String GET_GRP_LIST_MYRA="select GROUP_HEAD_ID ||'0' as id,GROUP_HEAD_NAME as text from GROUP_HEAD_MASTER where GROUP_HEAD_ID ||'0' in('10','20') ";

	public static String GET_ACTIVITY_LIST="select distinct am.activity_code as id,am.activity_code||'-'||activity_name as text from activity_master am inner join voyage v on v.activity_code=am.activity_code order by am.activity_code";
	
	public static String GET_ACTIVITY_NAME="select distinct am.activity_code||'-'||activity_name as activityname from activity_master am inner join voyage v on v.activity_code=am.activity_code where am.activity_code=?";
	
	public static String GET_VOYAGE_LIST="SELECT VOYAGE_ID id,VOYAGE_ID as text,VESSEL_ID as vesselCode FROM VOYAGE v inner join activity_master am on am.activity_code=v.activity_code where am.activity_code=? order by voyage_id ASC";
			
	
	public static String GET_VESSEL_LIST=""
			+ "select Vessel_code id,(Vessel_code || '-' || vessel_name) as text from vessel_master vm inner join "
			+ "VOYAGE v on v.VESSEL_ID=vm.Vessel_code inner join activity_master am on am.activity_code=v.activity_code where am.activity_code=? group by Vessel_code "
			+ "order by  vessel_name ASC";

	
	public static String GET_SERVICE_LIST=""
			+ "select sector_code id,(sector_code || '-' || sector_name) as text,sec_company_code as companycode from SECTOR_MASTER sm inner join "
			+ "VOYAGE v on v.sector_id=sm.sector_code inner join activity_master am on am.activity_code=v.activity_code where am.activity_code=? group by sector_code "
			+ "order by sector_name";

	
	public static String GET_OPENING_BALANCE ="select subCode, subName, openingbalancebc as openingBalance, totalbcdebit as totalBCDebit, totalbccredit as totalBCCredit, closingbalancebc as closingBalance, openingbalancetc as openingBalanceTC, totaltcdebit as tcDebit, totaltccredit as tcCredit, closingbalancetc as closingBalanceTC,  usdopeningbaldebit as usdOpeningBalDebit, usdopeningbalcredit as usdOpeningBalCredit, usdclosingbaldebit as usdClosingBalDebit, usdclosingbalcredit as usdClosingBalCredit, tcopeningbaldebit as tcOpeningBalDebit, tcopeningbalcredit as tcOpeningBalCredit, tcclosingbaldebit as tcClosingBalDebit, tcclosingbalcredit as tcClosingBalCredit, aedopeningbaldebit as aedOpeningBalDebit, aedopeningbalcredit as aedOpeningBalCredit, aedclosingbaldebit as aedClosingBalDebit, aedclosingbalcredit as aedClosingBalCredit,localopeningbalance,localtotaldebit,localtotalcredit,localclosingbalance";
	
	public static String GET_OPENING_BALANCE_SUB ="select openingbalancebc as openingBalance,closingbalancebc as closingBalance,subCode,subName from fn_sub_ledger_with_ah(?,TO_DATE(?,'DD/MM/YYYY'),TO_DATE(?,'DD/MM/YYYY'),?,?)";
	
	public static String GET_VIEW_REPORT1 = "select * from fn_gl_view1_op(?, TO_DATE(?,'DD/MM/YYYY'), TO_DATE(?,'DD/MM/YYYY'), ?, ?, ?, ?,?,?,?)";
	
	public static String GET_VIEW_REPORT1_MYRA = "select * from fn_gl_view1_op_myra(?, TO_DATE(?,'DD/MM/YYYY'), TO_DATE(?,'DD/MM/YYYY'), ?, ?, ?, ?)";
	
	public static String GET_VIEW_REPORT2 = "select * from fn_gl_view2_op(?, TO_DATE(?,'DD/MM/YYYY'), TO_DATE(?,'DD/MM/YYYY'), ?, ?, ?, ?, ?, ?)";
	
	// fn_gl_view3 has no AED columns; each row is one ledger line, so they are read from that line.
	public static String GET_VIEW_REPORT3 = "select v.*, coalesce(g.local_amt_debit_aed,0) as aeddebit, coalesce(g.local_amt_credit_aed,0) as aedcredit "
			+ "from fn_gl_view3(?, TO_DATE(?,'DD/MM/YYYY'), TO_DATE(?,'DD/MM/YYYY'), ?, ?,?,?,?) with ordinality v "
			+ "left join general_ledger g on g.ledger_no = v.ledgerno and g.particulars = v.transactionno "
			+ "order by v.ordinality";

	public static String GET_VIEW_REPORTTL = "select *, (bcDebit-bcCredit) as bcAmount,(tcDebit-tcCredit) as tcAmount from fn_gl_view3(?, TO_DATE(?,'DD/MM/YYYY'), TO_DATE(?,'DD/MM/YYYY'), ?, ?) order by subaccountcode";

	public static String GET_LEDGER_SEQ_REPORT ="select * from vw_gl_ledger_seq_report(?,?,?,?,?,?,?)";
	
	public static String GET_LEDGER_SEQ_REPORT_MYRA ="select * from vw_gl_ledger_seq_report_Myra(?,?,?,?,?,?,?)";

	public static String getvoyagelist="SELECT string_agg(VOYAGE_ID,',') FROM VOYAGE v inner join activity_master am on am.activity_code=v.activity_code where am.activity_code=?";
	
	public static String GET_VIEW_REPORT1_CURRENCY_BASED = "SELECT sub_group_code AS subGroupCode, sub_group_acct_name AS subGroupName, usd_openingbal AS usdOpeningBal, usddebit AS usdDebit, usdcredit AS usdCredit, usd_closingbal AS usdClosingBal, tc_openingbal AS tcOpeningBal, tc_debit AS tcDebit, tc_credit AS tcCredit, tc_closingbal AS tcClosingBal, usd_openingbal_debit AS usdOpeningBalDebit, usd_openingbal_credit AS usdOpeningBalCredit, usd_closingbal_debit AS usdClosingBalDebit, usd_closingbal_credit AS usdClosingBalCredit, tc_openingbal_debit AS tcOpeningBalDebit, tc_openingbal_credit AS tcOpeningBalCredit, tc_closingbal_debit AS tcClosingBalDebit, tc_closingbal_credit AS tcClosingBalCredit, aed_openingbal_debit AS aedOpeningBalDebit, aed_openingbal_credit AS aedOpeningBalCredit, aed_closingbal_debit AS aedClosingBalDebit, aed_closingbal_credit AS aedClosingBalCredit,aedopeningbalance,aeddebit,aedcredit,aedclosingbalance FROM fn_gl_view1_op_with_latest1(?, TO_DATE(?,'DD/MM/YYYY'), TO_DATE(?,'DD/MM/YYYY'), ?, ?, ?, ?,?, ?, ?)";

	public static String GET_VIEW_REPORT2_CURRENCY_BASED = "SELECT accountheadcode, accountheadname, usd_openingbal AS usdOpeningBal, usddebit AS usdDebit, usdcredit AS usdCredit, usd_closingbal AS usdClosingBal, tc_openingbal AS tcOpeningBal, tc_debit AS tcDebit, tc_credit AS tcCredit, tc_closingbal AS tcClosingBal, usd_openingbal_debit AS usdOpeningBalDebit, usd_openingbal_credit AS usdOpeningBalCredit, usd_closingbal_debit AS usdClosingBalDebit, usd_closingbal_credit AS usdClosingBalCredit, tc_openingbal_debit AS tcOpeningBalDebit, tc_openingbal_credit AS tcOpeningBalCredit, tc_closingbal_debit AS tcClosingBalDebit, tc_closingbal_credit AS tcClosingBalCredit, aed_openingbal_debit AS aedOpeningBalDebit, aed_openingbal_credit AS aedOpeningBalCredit, aed_closingbal_debit AS aedClosingBalDebit, aed_closingbal_credit AS aedClosingBalCredit,aedopeningbalance,aeddebit,aedcredit,aedclosingbalance FROM fn_gl_view2_op_with_latest1(?, TO_DATE(?,'DD/MM/YYYY'), TO_DATE(?,'DD/MM/YYYY'), ?, ?, ?, ?, ?, ?)";

	public static String GET_VIEW_REPORT3_CURRENCY_BASED = "SELECT * FROM fn_gl_view3_with_latest1(?, TO_DATE(?,'DD/MM/YYYY'), TO_DATE(?,'DD/MM/YYYY'), ?, ?,?,?,?)";

	public static final String GET_GENERAL_LEDGER_OP_CURRBASED = "select acct_head_code as accountHeadCode, acct_head_name as accountHeadName, openingbalancebc as openingBalance, totalbcdebit as totalBCDebit, totalbccredit as totalBCCredit, closingbalancebc as closingBalance, openingbalancetc as openingBalanceTC, totaltcdebit as tcDebit, totaltccredit as tcCredit, closingbalancetc as closingBalanceTC, aedopeningbalance,aeddebit,aedcredit,aedclosingbalance,  usdopeningbaldebit as usdOpeningBalDebit, usdopeningbalcredit as usdOpeningBalCredit, usdclosingbaldebit as usdClosingBalDebit, usdclosingbalcredit as usdClosingBalCredit, tcopeningbaldebit as tcOpeningBalDebit, tcopeningbalcredit as tcOpeningBalCredit, tcclosingbaldebit as tcClosingBalDebit, tcclosingbalcredit as tcClosingBalCredit, aedopeningbaldebit as aedOpeningBalDebit, aedopeningbalcredit as aedOpeningBalCredit, aedclosingbaldebit as aedClosingBalDebit, aedclosingbalcredit as aedClosingBalCredit";

}

