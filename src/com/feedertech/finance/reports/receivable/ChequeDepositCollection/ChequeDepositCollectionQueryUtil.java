package com.feedertech.finance.reports.receivable.ChequeDepositCollection;

public class ChequeDepositCollectionQueryUtil {

	public static final String GET_CHQ_DEPO_HDR_LIST = "select * from   vw_cheque_deposit_summary_payerwise(?,?,?,?,?,?)";

	public static String GET_SOA_DTL_LIST = "select * from vw_cheque_deposit_preview(?,?)";

	public static String GET_PAYER_BASED_ON_AGENT = " select ACCT_HEAD_CODE as id ,ACCT_HEAD_CODE ||  ' - ' || PAYER_NAME as text from payer_master   "
			+ "  LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID = PAYER_COUNTRY_ID   "
			+ " where payer_country_id= (select vendor_country_id from vendor_master  where acct_head_code  in (select acct_head_code from vendor_agent_mapping where emp_id=?))  "
			+ "  and CM.COUNTRY_ID =?  ";

	public static String GET_SUBACCOUNT_TRADE_DEBTORS_PAYER_ONLY = "  select ACCT_HEAD_CODE as id ," + "ACCT_HEAD_CODE ||  ' - ' ||  PAYER_NAME as text from payer_master "
			+ "   LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID = PAYER_COUNTRY_ID " + "   where PAYER_CODE is not null  and payer_active='Y'   and CM.COUNTRY_ID = ?" + "   union "
			+ "   select ACCT_HEAD_CODE as id ,ACCT_HEAD_CODE ||  ' - ' || mlo_name as text from mlo_master " + "   LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID = mlo_country_id "
			+ "             where mlo_code  is not null  and " + "   ACCT_HEAD_CODE in ('CPER0005', "
			+ "  'CINT0011','CABU0001','CNYK0001','CSML0001','CINT0002')  and CM.COUNTRY_ID = ? ";

	public static String GET_SUBACCOUNT_TRADE_DEBTORS_CUSTOMER_ONLY = "	 SELECT ACCT_HEAD_CODE as id,ACCT_HEAD_CODE ||  ' - ' || MLO_NAME as text from mlo_master"
			+ "  LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID = mlo_country_id " + " where MLO_CODE is not null  and mlo_active='Y' " + "  and CM.COUNTRY_ID = ?";

	public static String GET_SOA_DTL_LIST1 = "WITH VESSELINFO as ( "
			+ "select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a, singleinvoice_bl_dtl b, vessel_master c "
			+ "   where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no "
			+ " UNION select invoice_no,vessel as vessel_name,VOYAGE_CODE as voyage  from GENERALINVOICE_HDR "
			+ "   UNION select transaction_no, '' as vessel, Voyage from transactions_in_old "
			+ "    Union select invoice_no, vessel AS vessel_name, VOYAGE AS voyage  from phc_invoice_bl_dtl "
			+ ")"
			+ ", CBD1 as ("
			+ "      SELECT Voucher_NO,SUB_ACCOUNT_CODE,nvl(vessel_id, '') vessel_id,nvl(voyage_no, '') voyage_no,COMPANY,nvl(sector_id, '') sector_id"
			+ "               ,sum(BC_AMOUNT) BC_AMOUNT,sum(TC_AMOUNT) TC_AMOUNT"
			+ "       FROM cashbank_receipt_dtl"
			+ "       WHERE acct_head = '20020002'  "
			+ "       GROUP BY Voucher_NO,SUB_ACCOUNT_CODE,nvl(vessel_id, ''),nvl(voyage_no, ''),COMPANY,nvl(sector_id, '')"
			+ ")"
			+ ", CBD2 as ( "
			+ " select receipt_voucher_no, acct_head, sum(rcd_amt_local) rcd_local, sum(rcd_amt_usd) rcd_usd"
			+ "      from CB_RECEIPT_INVOICE_DTL  WHERE acct_head_code = '20020002' group by receipt_voucher_no, acct_head"
			+ ")"
			+ ", CBD as  ("
			+ "  select Voucher_NO,SUB_ACCOUNT_CODE,  vessel_id,  voyage_no,COMPANY,  sector_id,"
			+ "    BC_AMOUNT - COALESCE(rcd_usd,0) BC_AMOUNT,  TC_AMOUNT - COALESCE(rcd_local,0)  TC_AMOUNT"
			+ "  from CBD1 left join CBD2 on Voucher_NO = receipt_voucher_no and SUB_ACCOUNT_CODE = acct_head"
			+ " where abs(BC_AMOUNT - COALESCE(rcd_usd,0)) > 0"
			+ ")"
			+ ", I as ( "
			+ "  select * from "
			+ "   ("
			+ "    select INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,TC_AMOUNT as tcAmount,MLO,VESSEL,VOYAGE_CODE,POL,POD,GI_COMPANY_CODE COMPANY, '' as sailingDate,SECTOR as service "
			+ "     from GENERALINVOICE_HDR"
			+ "    union "
			+ "   select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SBL.VESSEL as VESSEL,SBL.VOYAGE as VOYAGE , BLH.POL as POL,"
			+ "     (case when BLH.FPOD is not null then BLH.FPOD else BLH.POD end) as POD,SI_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service "
			+ "   from SINGLEINVOICE_HDR SIH LEFT JOIN SINGLEINVOICE_BL_DTL SBL ON SBL.INVOICE_NO =SIH.INVOICE_NO "
			+ "    LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =SBL.BL_NO LEFT JOIN VOYAGE ON SBL.VOYAGE = VOYAGE_ID"
			+ "    LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND SBL.VOYAGE=LS.VOYAGE_ID AND BLH.LOADING_NO =LS.LOADING_ID )"
			+ "    union "
			+ "     select INVOICE_NO, INVOICE_DT, TOTAL,AMTTOTAL,PAYER as MLO ,'' as VESSEL,'' as VOYAGE ,'' as POL,'' as POD,'' as COMPANY, '' as sailingDate,'' as service  from PHC_INVOICE_HDR "
			+ "    union "
			+ "     select CREDITNOTE_NO as INVOICE_NO, CREDITNOTE_DATE as INVOICE_DT, - BC_AMOUNT,-TC_AMOUNT,CREDITNOTE_ACCOUNT_HEAD as MLO,  vessel_name  AS VESSEL,"
			+ "      voyage AS VOYAGE ,'' as POL,'' as POD,COMPANY_CODE as COMPANY,'' as sailingDate,'' as service"
			+ "    from CREDITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=CREDITNOTE_INVOICE_NO"
			+ "    union  "
			+ "    select DEBITNOTE_NO as INVOICE_NO, DEBITNOTE_DATE as INVOICE_DT,  BC_AMOUNT,TC_AMOUNT,DEBITNOTE_ACCOUNT_HEAD as MLO, vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,"
			+ "     '' as POD,COMPANY_CODE as COMPANY,'' as sailingDate,'' as service"
			+ "    from DEBITNOTE_HDR  LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=DEBITNOTE_INVOICE_NO"
			+ "    union "
			+ "    select TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,TC_AMOUNT,NEW_PAYER_CODE,  '' as VESSEL,VOYAGE ,POL, POD , COMPANY_CODE as COMPANY,TO_CHAR(SAILING_DATE,'DD-MM-YYYY') as sailingDate,SECTOR as service"
			+ "     from TRANSACTIONS_IN_OLD "
			+ "     UNION "
			+ "	SELECT CBD.Voucher_NO,CBH.VOUCHER_DT,- CBD.BC_AMOUNT,- CBD.TC_AMOUNT,CBD.SUB_ACCOUNT_CODE, vessel_name, voyage_no,'' AS POL,'' AS POD ,COMPANY,'' AS sailingdate,sector_id "
			+ "	FROM CBD " + "    left join vessel_master on vessel_code = vessel_id" + "	LEFT JOIN CASHBANK_RECEIPT_HDR CBH using (Voucher_NO)"
			+ "	WHERE CBD.SUB_ACCOUNT_CODE IS NOT NULL	AND CBH.actual_voucher_no IS NULL" + "		AND CBH.voucher_no NOT IN ("
			+ "         SELECT actual_voucher_no FROM cashbank_receipt_hdr" + "          WHERE actual_voucher_no IN (SELECT Voucher_NO FROM cashbank_receipt_hdr)"
			+ "        UNION" + "         SELECT Voucher_NO FROM CASHBANK_RECEIPT_DTL WHERE ACCT_HEAD = '20020002' GROUP BY Voucher_NO HAVING sum(BC_AMOUNT) = 0" + "   	) "
			+ "       UNION " + "       select PH.INVOICE_NO, PH.INVOICE_DT, PH.TOTAL,PH.AMTTOTAL,PH.PAYER as MLO,PHCBL.VESSEL as VESSEL,PHCBL.VOYAGE as VOYAGE , "
			+ "       BLH.POL as POL,BLH.POD as POD,PHC_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service" + "        from PHC_INVOICE_HDR PH "
			+ "        LEFT JOIN PHC_INVOICE_BL_DTL PHCBL ON PHCBL.INVOICE_NO =PH.INVOICE_NO  "
			+ "       LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =PHCBL.BL_NO LEFT JOIN VOYAGE ON PHCBL.VOYAGE = VOYAGE_ID "
			+ "       LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND PHCBL.VOYAGE=LS.VOYAGE_ID  AND BLH.LOADING_NO =LS.LOADING_ID ) " + "       ) temp "
			+ "       WHERE INVOICE_NO NOT IN (select INVOICE_NO from TEMP_INVOICE_SOA) AND MLO = ? )" + "   , R as( "
			+ "     select INVOICE, Sum(RCD_AMT_USD) RCDAMD,sum(RCD_AMT_LOCAL) RCDLOC" + "      from CB_RECEIPT_INVOICE_DTL CBI "
			+ "     left join CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBI.RECEIPT_VOUCHER_NO WHERE CBI.ACCT_HEAD = ?"
			+ "     AND CBI.RECEIPT_VOUCHER_NO NOT BETWEEN 'SIBR1600001' AND 'SIBR1600557' group by INVOICE ) " + "   , K as ( "
			+ "      select INVOICE, Sum(RCD_AMT_USD) RCDAMD,sum(RCD_AMT_LOCAL) RCDLOC from CB_RECEIPT_INVOICE_DTL CBI  "
			+ "     left join CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBI.RECEIPT_VOUCHER_NO  "
			+ "     where RECEIPT_VOUCHER_NO between 'SIBR1600001'  AND 'SIBR1600557'  group by INVOICE )" + "   ,Pending as ("
			+ "     select INVOICE_NO, INVOICE_DT, INVAMT, COALESCE(RCDAMD,0) RCDAMD , INVAMT - COALESCE(RCDAMD,0) Balance,   "
			+ "    (current_date - INVOICE_DT::date)  age_in_days,  " + "    VESSEL,VOYAGE_CODE,POL,POD,MLO,COMPANY,sailingDate,service,tcamount - COALESCE(RCDLOC,0) tcamount    "
			+ "    from I left outer join R on I.INVOICE_NO = R.INVOICE   where abs(INVAMT - COALESCE(RCDAMD, 0)) > 1 )   "
			+ "select INVOICE_NO as transactionNo, TO_CHAR(INVOICE_DT,'DD-MM-YYYY') as transactiondate, INVAMT transactionAmount, "
			+ "RCDAMD receivedAmount, Balance balanceAmount, age_in_days as ageInDays,VESSEL as vessel,VOYAGE_CODE as voyage,POL as pol, "
			+ "POD as pod,MLO as payerCode,PM.PAYER_NAME as payerName,COMPANY as company,CM.COUNTRY_NAME as location,sailingDate,service,tcAmount from Pending "
			+ "LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE=MLO " + "LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID = PM.PAYER_COUNTRY_ID ";

	public static String GET_VIEW_DATA = 
			"with T as (SELECT cbd.sub_account_code as payerCode, voucher_no as voucherNo, cbd.bc_amount as pdcamount,cbh.cheque_no as chequeNo ,to_char(cbh.voucher_dt,'dd/mm/yyyy') as toDate "
					+ "FROM cashbank_receipt_hdr cbh "
					+ "INNER JOIN cashbank_receipt_dtl cbd using(voucher_no)"
					+ " WHERE cbh.bank_acct = '10090004' and null_or_empty(voucher_new) and voucher_dt >= '01/01/2017'::date  "
					+ "and trim(cbh.voucher_no) not in (select trim(voucher_new) from cashbank_receipt_hdr where not null_or_empty(voucher_new)) "
					+ "and cbd.sub_account_code = ?),res as ( select payerCode, sum(pdcamount) pdcamount,voucherNo,chequeNo,toDate from t "
					+ "group by payerCode,voucherNo,chequeNo,toDate order by toDate asc)select * from res where pdcamount !=0";

	
	public static String cheque_depremarks = "insert into cheque_depremarks values (?,?,?)";
	
	public static String update_cheque_depremarks = "update cheque_depremarks set remarks = ? where payer_code = ? ";
	
	public static String check_payer_code_exist = "SELECT PAYER_CODE FROM CHEQUE_DEPREMARKS WHERE PAYER_CODE = ?";

	//public static String GET_PR_ID = "select pr_id from presentation_realisation_dtl where customer =?";
	
	//public static String GET_PR_COUNT = "select count(*)-1 from presentation_realisation_dtl where pr_id =?";
	
	public static String GET_CREDIT_AMOUNT = "select coalesce(sum(amount),0) from presentation_realisation where customer = ?";
	
	public static String GET_AMOUNT = " select sum(balance) from  vw_cheque_deposit_summary1(?,?,?,?,?,?)  ";

	public static String GET_COUNTRY_LIST = "select distinct location as text,CM.COUNTRY_ID as id from vw_cheque_deposit_preview('C0001','')  LEFT JOIN COUNTRY_MASTER CM ON CM.country_name = location where not null_or_empty(CM.COUNTRY_ID) order by location ";

	public static String GET_COUNTRY_LIST_for_E294 = "select distinct location as text,CM.COUNTRY_ID as id from vw_cheque_deposit_preview('C0001','')  LEFT JOIN COUNTRY_MASTER CM ON CM.country_name = location where CM.COUNTRY_ID='C0017' and not null_or_empty(CM.COUNTRY_ID) order by location ";

}
