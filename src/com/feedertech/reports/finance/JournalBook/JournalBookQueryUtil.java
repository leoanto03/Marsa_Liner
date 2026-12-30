package com.feedertech.reports.finance.JournalBook;

public class JournalBookQueryUtil {

			
//			
//			public static final String GET_JOURNAL_BOOK_REPORT = 
//					
//
//                 "   select  JVHDR.JOURNAL_NO jvNumber, TO_CHAR(JVHDR.JOURNAL_DATE,'DD/MM/YYYY') dataOfIssue,   "     
//                      + "     JVHDR.JOURNAL_NARRATION narration, JOURNAL_ACCOUNT_HEAD as accountCode, ahm.ACCT_HEAD_NAME as accountName, "    
//                        + "      JOURNAL_CURRENCY as currency,         "        
//                        + "     SUB_ACCOUNT_CODE as subAccountCode,      COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'')   "          
//                          + "    || COALESCE(vm.vendor_name,'') || COALESCE(sm.name,'') as subAccountName,     "            
//          + "        SUB_GROUP_CODE as subGroupAccount, Sg.Sub_Group_Acct_Name as subGroupAcctName,     "    
//           + "         JVHDR.journal_company_code as companyCode,CM.SHORT_NAME as companyName  ,        "           
//           + "      sum(JOURNAL_DEBIT) as tcDebitAmount,      "      
//           + "      sum(JOURNAL_DEBITUSD) as bcDebitAmount,      "      
//           + "      sum(JOURNAL_DEBIT-JOURNAL_CREDIT) as tcAmount,     "            
//           + "      sum(JOURNAL_CREDIT) as tcCreditAmount,     "        
//            + "    sum( JOURNAL_CREDITUSD) as bcCreditAmount,        "    
//             + "    sum(JOURNAL_DEBITUSD-JOURNAL_CREDITUSD) as bcAmount    "           
//            + "     FROM JOURNALVOUCHER_DTL JVD           "      
//                + "    LEFT JOIN JOURNALVOUCHER_HDR JVHDR on JVHDR.JOURNAL_NO = JVD.journal_no    "           
//              + "    LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE    "              
//                  + "         LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = JOURNAL_ACCOUNT_HEAD      "           
//                       + "    LEFT JOIN  Payer_Master payer on payer.acct_head_code = SUB_ACCOUNT_CODE       "          
//   + "      LEFT JOIN  Mlo_Master mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE       "          
//    + "      LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE    "             
//     + "     LEFT JOIN  STAFF_MASTER sm on sm.acct_code = SUB_ACCOUNT_CODE       "          
//     + "     LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=JVHDR.journal_company_code     "         
//     + " where JVHDR.journal_company_code = ? AND JVHDR.JOURNAL_DATE between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY') "
//    
//     + "    group by  jvNumber,dataOfIssue,narration,accountCode,accountName, "    
//     + "   JOURNAL_CURRENCY,subAccountCode,subAccountName,subGroupAccount,subGroupAcctName "    
//     + "   ,companyCode,companyName "    ;
			
			public static final String GET_JOURNAL_BOOK_REPORT_OLD = "with a as( "
					+ "select INVOICE_NO voucher_no, jv_no, company_code from   purchase_invoice_hdr  union "
					+ "select voucher_no voucher_no,  jv_no, company_code  from cashbank_pay_hdr  union "
					+ "select voucher_no voucher_no, jv_no, company_code   from cashbank_receipt_hdr  union "
					+ "select pur_creditnote_no voucher_no,  jv_no,  pur_company_code from purchase_creditnote_hdr  union "
					+ "select journal_no voucher_no, reverse_jv, journal_company_code  from journalvoucher_hdr union "
					+ "select INVOICE_NO voucher_no, journal_no jv_no, company_code  from  voyage_provi_alloc "
					+ ") "
					+ "select  voucher_no,JVHDR.JOURNAL_NO jvNumber,JVHDR.REF_NO refNo, TO_CHAR(JVHDR.JOURNAL_DATE,'DD/MM/YYYY') dataOfIssue, "
					+ "journal_voyage as voyage, vlm.vessel_name as Vessel, journal_sector as sector, "
					+ "JVHDR.JOURNAL_NARRATION narration, JOURNAL_ACCOUNT_HEAD as accountCode, ahm.ACCT_HEAD_NAME as accountName, "
					+ "JOURNAL_CURRENCY as currency, "
					+ "SUB_ACCOUNT_CODE as subAccountCode, COALESCE(mlo.mlo_name,'') || COALESCE(payer.payer_name,'') "
					+ "|| COALESCE(vm.vendor_name,'') || COALESCE(sm.name,'') as subAccountName, "
					+ "SUB_GROUP_CODE as subGroupAccount, Sg.Sub_Group_Acct_Name as subGroupAcctName, "
					+ "JVHDR.journal_company_code as companyCode,CM.SHORT_NAME as companyName  , "
					+ "sum(JOURNAL_DEBIT) as tcDebitAmount, "
					+ "sum(JOURNAL_DEBITUSD) as bcDebitAmount, "
					+ "sum(JOURNAL_DEBIT-JOURNAL_CREDIT) as tcAmount, "
					+ "sum(JOURNAL_CREDIT) as tcCreditAmount, "
					+ "sum( JOURNAL_CREDITUSD) as bcCreditAmount, "
					+ "sum(JOURNAL_DEBITUSD-JOURNAL_CREDITUSD) as bcAmount "
					+ "FROM JOURNALVOUCHER_DTL JVD "
					+ "LEFT JOIN JOURNALVOUCHER_HDR JVHDR on JVHDR.JOURNAL_NO = JVD.journal_no "
					+ "LEFT JOIN a on JVHDR.JOURNAL_NO = a.jv_no "
					+ "LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE "
					+ "LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = JOURNAL_ACCOUNT_HEAD "
					+ "LEFT JOIN  Payer_Master payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
					+ "LEFT JOIN  Mlo_Master mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
					+ "LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE "
					+ "LEFT JOIN  STAFF_MASTER sm on sm.acct_code = SUB_ACCOUNT_CODE "
					+ "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=JVHDR.journal_company_code "
					+ "LEFT JOIN vessel_master vlm on vlm.vessel_code = journal_vessel "
					+ "where JVHDR.JOURNAL_DATE between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY') ";
 
			public static final String GET_JOURNAL_BOOK_REPORT_OLD_2 = "with a as( select INVOICE_NO voucher_no, jv_no, company_code from   purchase_invoice_hdr  union select voucher_no voucher_no,  jv_no, company_code  from cashbank_pay_hdr  union select voucher_no voucher_no, jv_no, company_code   from cashbank_receipt_hdr  union select pur_creditnote_no voucher_no,  jv_no,  pur_company_code from purchase_creditnote_hdr  union select journal_no voucher_no, reverse_jv, journal_company_code  from journalvoucher_hdr union select INVOICE_NO voucher_no, journal_no jv_no, company_code  from  voyage_provi_alloc )"

					+ " select distinct case when JVHDR.journal_no like 'JVTS%' then substring(JVHDR.journal_no,1,4) when JVHDR.journal_no like 'JVPR%' then substring(JVHDR.journal_no,1,4) "  
			+ " when JVHDR.journal_no like 'MJVT%' then substring(JVHDR.journal_no,1,4)"
			+ " when JVHDR.journal_no like 'RJVT%' then substring(JVHDR.journal_no,1,4) when JVHDR.journal_no like 'JV%' then substring(JVHDR.journal_no,1,2) else '' end as sourcecode,JVHDR.JOURNAL_NO jvNumber,"
			+ " TO_CHAR(JVHDR.JOURNAL_DATE,'DD/MM/YYYY') dataOfIssue, JOURNAL_ACCOUNT_HEAD as accountCode,ahm.ACCT_HEAD_NAME as accountName, JVHDR.JOURNAL_NARRATION narration,"
			+ " CM.company_name as companyName ,jvhdr.journal_created_by as postedcode,em.emp_name as postedby,(SELECT extract(month from journal_created_dt)) ||  ' - ' || (SELECT extract(year from journal_created_dt)) as postedate,journal_created_dt as postedtime ,"
			+ " COALESCE(mlo.mlo_name,'')  as customername, COALESCE(payer.payer_name,'') as payername,COALESCE(vm.vendor_name,'')   as suppliername,COALESCE(sm.name,'')   as staffname,"
			+ " voucher_no,JVHDR.REF_NO refNo, JOURNAL_CURRENCY as currency, SUB_ACCOUNT_CODE as subAccountCode, "
			 + " Sg.Sub_Group_Acct_Name as subGroupAcctName, JVHDR.journal_company_code as companyCode, sum(JOURNAL_DEBIT) as tcDebitAmount, sum(JOURNAL_DEBITUSD) as bcDebitAmount, sum(JOURNAL_DEBIT-JOURNAL_CREDIT) as  tcAmount, sum(JOURNAL_CREDIT) as tcCreditAmount, sum( JOURNAL_CREDITUSD) as bcCreditAmount, "
			+ " sum(JOURNAL_DEBITUSD-JOURNAL_CREDITUSD) as bcAmount,journal_voyage as voyage, vlm.vessel_name as Vessel, journal_sector as sector"
			 + " FROM JOURNALVOUCHER_DTL JVD "
			+ " LEFT JOIN JOURNALVOUCHER_HDR JVHDR on JVHDR.JOURNAL_NO = JVD.journal_no "
			+ " LEFT JOIN a on JVHDR.JOURNAL_NO = a.jv_no LEFT JOIN Sub_Group_Acct_Master sg on Sg.Sub_Group_Acct_Code = SUB_GROUP_CODE "
			+ " LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = JOURNAL_ACCOUNT_HEAD "
			+ " LEFT JOIN  Payer_Master payer on payer.acct_head_code = SUB_ACCOUNT_CODE "
			+ " LEFT JOIN  Mlo_Master mlo on mlo.acct_head_code = SUB_ACCOUNT_CODE "
			+ " LEFT JOIN  VENDOR_MASTER vm on vm.acct_head_code = SUB_ACCOUNT_CODE "
			+ " LEFT JOIN  STAFF_MASTER sm on sm.acct_code = SUB_ACCOUNT_CODE "
			+ " LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE=JVHDR.journal_company_code"
			+ " LEFT JOIN employee_master em on em.emp_id=JVHDR.journal_created_by"
			+ " LEFT JOIN vessel_master vlm on vlm.vessel_code = journal_vessel"
			+ " where JVHDR.JOURNAL_DATE between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY') ";
			
			


			
			public static final String GET_JOURNAL_BOOK_REPORT = "	select distinct case when JVHDR.journal_no like 'JVTS%' then substring(JVHDR.journal_no,1,4) when JVHDR.journal_no like 'GMAJV%' then substring(JVHDR.journal_no,1,5)  when JVHDR.journal_no like 'JVPR%' then substring(JVHDR.journal_no,1,4)  when JVHDR.journal_no like 'MJVT%'  then substring(JVHDR.journal_no,1,4) when JVHDR.journal_no like 'RJVT%' then substring(JVHDR.journal_no,1,4) when JVHDR.journal_no like 'JV%' then substring(JVHDR.journal_no,1,2) else '' end as sourcecode,JVHDR.JOURNAL_NO jvNumber, TO_CHAR(JVHDR.JOURNAL_DATE,'DD/MM/YYYY') dataOfIssue, JOURNAL_ACCOUNT_HEAD as accountCode,ahm.ACCT_HEAD_NAME as accountName, "
					+ " JVHDR.JOURNAL_NARRATION narration, companyname(JVHDR.journal_company_code) as companyName , "
			+ " coalesce(sum(JOURNAL_CREDIT),0.00) as tcCreditAmount,coalesce(sum(JOURNAL_DEBIT),0.00) as tcDebitAmount, "
			+ " coalesce(sum(JOURNAL_CREDITUSD),0.00) as bcCreditAmount,coalesce(sum(JOURNAL_DEBITUSD),0.00) as bcDebitAmount, "
			+ " get_empname(JVHDR.journal_created_by) as postedby,"
			+ " (SELECT extract(month from journal_created_dt)) ||  ' - ' || (SELECT extract(year from journal_created_dt)) as postedate,"
		+ " 	journal_created_dt as postedtime " 
		+ " 	,(select custcode from get_customer_name(SUB_ACCOUNT_CODE)   as custcode),(select customername from get_customer_name(SUB_ACCOUNT_CODE)   as customername) "
		+ " 	,(select vendorcode from get_vendor_name(SUB_ACCOUNT_CODE)   as vendorcode),(select vendorname from get_vendor_name(SUB_ACCOUNT_CODE)   as vendorname) "
		+ " 	,(select payercode from get_payer_name(SUB_ACCOUNT_CODE)   as payercode),(select payername from get_payer_name(SUB_ACCOUNT_CODE)   as payername)"
		+ " 	,(select staffcode from get_staff_name(SUB_ACCOUNT_CODE)   as staffcode),(select staffname from get_staff_name(SUB_ACCOUNT_CODE)   as staffname), SUB_ACCOUNT_CODE as subAccountCode, JVHDR.journal_company_code as companyCode,SUB_ACCOUNT_CODE as subAccountCode  FROM JOURNALVOUCHER_DTL JVD "
		+ " 	  LEFT JOIN JOURNALVOUCHER_HDR JVHDR on JVHDR.JOURNAL_NO = JVD.journal_no   LEFT JOIN ACCOUNT_HEAD_MASTER ahm ON ahm.ACCT_HEAD_CODE = JOURNAL_ACCOUNT_HEAD "
		+ "where JVHDR.JOURNAL_DATE between TO_DATE (?, 'DD-MM-YYYY') and TO_DATE (?, 'DD-MM-YYYY')";
			



			
}
