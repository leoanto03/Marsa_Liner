package com.feedertech.reports.finance.receivableAgewise;

public class ReceivableAgewiseQueryUtil {
	
	public final static String GETLIST2 = "select company_code , forecast_amt , payer_id from receivable_forecasting "
			                +   " where  to_char(?, 'YYYY-MM') = to_char(now(), 'YYYY')  ";
	
	 public static final String GET_RECEIVABLE_FORE_CASTING = "SELECT payer_id ,company_code,forecast_amt FROM receivable_forecasting "
			   + "WHERE  to_char(to_date(?, 'DD/MM/YYYY'), 'YYYY-MM') = to_char(created_dt, 'YYYY-MM')";

	public final static String GET_RECEIVABLE_AGEWISE_HDR = "select  * from recagw_soa_consolidated_aed(?,?,'','','',?)";
	 public final static String GET_RECEIVABLE_AGEWISE_TEST =  "select CM.COUNTRY_NAME as location  from PAYER_MASTER PM  LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID =PM.PAYER_COUNTRY_ID where   PM.payment_center_country = ?";
	 
		public final static String GET_RECEIVABLE_AGEWISE_EXPORT_FORMAT3 = "select  * from export_receivable_format3_aed(?,?,'','','',?)";

		
/*	public final static String GET_RECEIVABLE_AGEWISE_HDR = "With I as ( select * from ( select MLO CUSTOMER, INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,GI_COMPANY_CODE as COMPANY from GENERALINVOICE_HDR  union all select AGENT, INVOICE_NO, INVOICE_DT, TOTAL,SI_COMPANY_CODE from SINGLEINVOICE_HDR  union all select PAYER, INVOICE_NO, INVOICE_DT, TOTAL,'' as COMPANY from PHC_INVOICE_HDR  union all  select CREDITNOTE_ACCOUNT_HEAD, CREDITNOTE_NO, CREDITNOTE_DATE, -BC_AMOUNT,COMPANY_CODE as COMPANY "
			+ " from CREDITNOTE_HDR union all "
			+ "			  select DEBITNOTE_ACCOUNT_HEAD, DEBITNOTE_NO, DEBITNOTE_DATE, BC_AMOUNT,COMPANY_CODE as COMPANY from DEBITNOTE_HDR union all "
			+ "			    select NEW_PAYER_CODE,TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,COMPANY_CODE as COMPANY from TRANSACTIONS_IN_OLD "
			+ "			    where TRANSACTION_DT::date >= to_date(?, 'DD/MM/YYYY') "
			+ "			   union all "
			+ "			 "
			+ "			  SELECT CBD.SUB_ACCOUNT_CODE,CBD.Voucher_NO,CBH.VOUCHER_DT,- CBD.BC_AMOUNT,COMPANY "
			+ "			  FROM CASHBANK_RECEIPT_DTL CBD "
			+ "	          LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.Voucher_NO = CBD.Voucher_NO "
			+ "	          WHERE CBD.SUB_ACCOUNT_CODE IS NOT NULL AND CBD.ACCT_HEAD = '20020002' "
			+ "	              AND CBH.actual_voucher_no IS NULL "
			+ "	              AND CBH.voucher_no NOT IN (SELECT actual_voucher_no FROM cashbank_receipt_hdr "
			+ "	                                    WHERE actual_voucher_no IN ( SELECT Voucher_NO  FROM cashbank_receipt_hdr ) "
			+ "	                                   ) "
			+ "			 "
			+ " "
			+ "			 "
			+ "			 "
			+ "			   UNION all select PAYER,INVOICE_NO, INVOICE_DT, TOTAL,PHC_COMPANY_CODE from PHC_INVOICE_HDR ) temp "
			+ "			 WHERE INVOICE_DT <= TO_DATE(?,'DD-MM-YYYY') AND INVOICE_NO NOT IN (select INVOICE_NO from TEMP_INVOICE_SOA)), "
			+ "			 R AS (SELECT INVOICE, SUM(RCD_AMT_USD) RCDAMD "
			+ "			 FROM ( select INVOICE, VOUCHER_DT, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "			 LEFT OUTER JOIN CASHBANK_RECEIPT_HDR H   ON H.VOUCHER_NO  = D.RECEIPT_VOUCHER_NO "
			+ "			 where RECEIPT_VOUCHER_NO not like 'CON%'  and RECEIPT_VOUCHER_NO not like 'SET%' "
			+ "			  AND RECEIPT_VOUCHER_NO not between 'SIBR1600001'  AND 'SIBR1600557' "
			+ "			 union all select INVOICE, contra_dt, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "			 LEFT OUTER JOIN contra_entry H   ON H.contra_no  = D.RECEIPT_VOUCHER_NO "
			+ "			 where RECEIPT_VOUCHER_NO like 'CON%' union all "
			+ "			 select INVOICE, setoff_dt, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "			 LEFT OUTER JOIN setoff H   ON H.setoff_no  = D.RECEIPT_VOUCHER_NO "
			+ "			 where RECEIPT_VOUCHER_NO like 'SET%'  ) T "
			+ "			 where VOUCHER_DT <=  TO_DATE(?,'DD-MM-YYYY')GROUP BY INVOICE ), "
			+ "			  K as (select INVOICE, Sum(RCD_AMT_USD) RCDAMD,sum(RCD_AMT_LOCAL) RCDLOC from CB_RECEIPT_INVOICE_DTL CBI "
			+ "			  left join CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBI.RECEIPT_VOUCHER_NO "
			+ "			  where RECEIPT_VOUCHER_NO between 'SIBR1600001'  AND 'SIBR1600700' "
			+ "			  group by INVOICE), "
			+ "			 T1 as (  select CUSTOMER, INVAMT - COALESCE(RCDAMD,0) Balance, (TO_DATE(?,'DD-MM-YYYY') - INVOICE_DT::date)  age_in_days,COMPANY as company "
			+ "			 from I left outer join R on I.INVOICE_NO = R.INVOICE    where INVAMT != COALESCE(RCDAMD,0) "
			+ "			  AND I.INVOICE_NO NOT IN (SELECT INVOICE_NO FROM I LEFT JOIN K ON K.INVOICE=I.INVOICE_NO WHERE  K.RCDAMD = I.INVAMT) "
			+ "			 ),P as ( select CUSTOMER, "
			+ "			 sum( case when age_in_days <=15 then  balance else 0 end) below15days, "
			+ "			 sum(case when age_in_days between 16 and 29 then  balance else 0 end) days30, "
			+ "			 sum(case when age_in_days between 0 and 30 then  balance else 0 end) days0to30, "
			+ "			 sum(case when age_in_days between 31 and 44 then  balance else 0 end) days45, "
			+ "			 sum(case when age_in_days between 31 and 44 then  balance else 0 end) days30to45, "
			+ "			 sum(case when age_in_days between 45 and 59 then  balance else 0 end) days45to60, "
			+ "			 sum(case when age_in_days >= 60 then  balance else 0 end) days60andabove, "
			+ "			 sum(case when age_in_days >= 90 then  balance else 0 end) days90andabove, "
			+ "			 sum(case when age_in_days >= 100 then  balance else 0 end) days100andabove, "
			+ "			 sum(case when age_in_days >= 120 then  balance else 0 end) days120andabove, "
			+ "			 sum(case when age_in_days between 46 and 89 then  balance else 0 end) days90, "
			+ "			 sum(case when age_in_days between 90 and 180 then  balance else 0 end) days180, "
			+ "			 sum(case when age_in_days > 180 then  balance else 0 end) above180days,  sum(balance) as balanceAmount,company from T1 "
			+ "			 group by CUSTOMER,company ) select CUSTOMER as customerCode, PM.PAYER_NAME customerName, COALESCE(PM.credit_days,0) as creditDays,COALESCE(credit_amnt,0.0) as creditLimit,COALESCE(sales_person,'') as accountManager, "
			+ "			 round(below15days :: numeric,2) as below15days, round(days30 :: numeric,2) as days30,round(days45 :: numeric,2) as days45, round(days90 :: numeric,2) as days90, round(days180 :: numeric,2) as days180, "
			+ "			 round(above180days :: numeric,2) as above180days, round(days0to30 :: numeric,2) as days0to30, round(days30to45 :: numeric,2) as days30to45,round(days45to60 :: numeric,2) as days45to60, "
			+ "			 round(days60andabove :: numeric,2) as days60andabove,round(days90andabove :: numeric,2) as days90andabove, "
			+ "			 round(balanceAmount :: numeric,2) as balanceAmount,round(days100andabove :: numeric,2) as days100andabove,round(days120andabove :: numeric,2) as days120andabove,CM.COUNTRY_NAME as location,company  from P , PAYER_MASTER PM "
			+ "			 LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID =PM.PAYER_COUNTRY_ID where P.CUSTOMER = PM.ACCT_HEAD_CODE   AND COMPANY = ?";
*/	public final static String GET_RECEIVABLE_AGEWISE_HDR_SOA_ = "With I as ( select * from ( "
			+ "select MLO CUSTOMER, INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,GI_COMPANY_CODE as COMPANY from GENERALINVOICE_HDR  union all "
			+ "select AGENT, INVOICE_NO, INVOICE_DT, TOTAL,SI_COMPANY_CODE from SINGLEINVOICE_HDR  union all "
			/*+ "select PAYER, INVOICE_NO, INVOICE_DT, TOTAL,'' as COMPANY from PHC_INVOICE_HDR  union all "*/
			+ "select CREDITNOTE_ACCOUNT_HEAD, CREDITNOTE_NO, CREDITNOTE_DATE, -BC_AMOUNT,COMPANY_CODE as COMPANY"
			+ " from CREDITNOTE_HDR union all "
			+ " select DEBITNOTE_ACCOUNT_HEAD, DEBITNOTE_NO, DEBITNOTE_DATE, BC_AMOUNT,COMPANY_CODE as COMPANY from DEBITNOTE_HDR union all "			
			+  "  select NEW_PAYER_CODE,TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,COMPANY_CODE as COMPANY from TRANSACTIONS_IN_OLD "
			/*+  "  where TRANSACTION_DT::date >= to_date(?, 'DD/MM/YYYY') "		*/		
			+ "  union all "
			
			
			+ " SELECT CBD.SUB_ACCOUNT_CODE "
			+ "	,CBD.Voucher_NO "
			+ "	,CBH.VOUCHER_DT "
			+ "	,- CBD.BC_AMOUNT "
			+ "	,COMPANY "
			+ "FROM ( "
			+ "	SELECT Voucher_NO "
			+ "		,SUB_ACCOUNT_CODE "
			+ "		,sum(BC_AMOUNT) BC_AMOUNT "
			+ "		,sum(TC_AMOUNT) TC_AMOUNT "
			+ "		,COMPANY "
			+ "	FROM cashbank_receipt_dtl "
			+ "	WHERE acct_head = '20020002' "
			+ "	GROUP BY Voucher_NO "
			+ "		,SUB_ACCOUNT_CODE "
			+ "		,COMPANY "
			+ "	) CBD "
			+ "LEFT JOIN CASHBANK_RECEIPT_HDR CBH using (Voucher_NO) "
			+ "WHERE CBD.SUB_ACCOUNT_CODE IS NOT NULL "
			+ "	AND CBH.actual_voucher_no IS NULL "
			+ "	AND CBH.voucher_no NOT IN ( "
			+ "		SELECT actual_voucher_no "
			+ "		FROM cashbank_receipt_hdr "
			+ "		WHERE actual_voucher_no IN ( "
			+ "				SELECT Voucher_NO "
			+ "				FROM cashbank_receipt_hdr "
			+ "				) "
			+ "		 "
			+ "		UNION "
			+ "		 "
			+ "		SELECT Voucher_NO "
			+ "		FROM CASHBANK_RECEIPT_DTL "
			+ "		WHERE ACCT_HEAD = '20020002' "
			+ "		GROUP BY Voucher_NO "
			+ "		HAVING sum(BC_AMOUNT) = 0 "
			+ "		)"
			
		/*	+ " select CBD.SUB_ACCOUNT_CODE,CBD.Voucher_NO,CBH.VOUCHER_DT,-CBD.BC_AMOUNT,COMPANY from CASHBANK_RECEIPT_DTL CBD LEFT JOIN CASHBANK_RECEIPT_HDR "
			+ " CBH ON CBH.Voucher_NO =CBD.Voucher_NO where CBD.SUB_ACCOUNT_CODE is not null and CBD.ACCT_HEAD='20020002'"*/
			
			
			+ "  UNION all select PAYER,INVOICE_NO, INVOICE_DT, TOTAL,PHC_COMPANY_CODE from PHC_INVOICE_HDR ) temp "
			+ "WHERE INVOICE_DT <= TO_DATE(?,'DD-MM-YYYY') AND INVOICE_DT >= TO_DATE(?,'DD-MM-YYYY') and INVOICE_NO NOT IN (select INVOICE_NO from TEMP_INVOICE_SOA)), "
			+ "R AS (SELECT INVOICE, SUM(RCD_AMT_USD) RCDAMD "
			+ "FROM ( select INVOICE, VOUCHER_DT, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN CASHBANK_RECEIPT_HDR H   ON H.VOUCHER_NO  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO not like 'CON%'  and RECEIPT_VOUCHER_NO not like 'SET%'"
			+ " AND RECEIPT_VOUCHER_NO not between 'SIBR1600001'  AND 'SIBR1600557' "
			+ "union all select INVOICE, contra_dt, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN contra_entry H   ON H.contra_no  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO like 'CON%' union all "
			+ "select INVOICE, setoff_dt, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN setoff H   ON H.setoff_no  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO like 'SET%'  ) T "
			+ "where VOUCHER_DT <=  TO_DATE(?,'DD-MM-YYYY')GROUP BY INVOICE ),"
			+ " K as (select INVOICE, Sum(RCD_AMT_USD) RCDAMD,sum(RCD_AMT_LOCAL) RCDLOC from CB_RECEIPT_INVOICE_DTL CBI "
			+ " left join CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBI.RECEIPT_VOUCHER_NO "
			+ " where RECEIPT_VOUCHER_NO between 'SIBR1600001'  AND 'SIBR1600700' "
			+ " group by INVOICE),"
			+ "T1 as (  select CUSTOMER, INVAMT - COALESCE(RCDAMD,0) Balance, (TO_DATE(?,'DD-MM-YYYY') - INVOICE_DT::date)  age_in_days,COMPANY as company "
			+ "from I left outer join R on I.INVOICE_NO = R.INVOICE    where INVAMT != COALESCE(RCDAMD,0)"
			+ " AND I.INVOICE_NO NOT IN (SELECT INVOICE_NO FROM I LEFT JOIN K ON K.INVOICE=I.INVOICE_NO WHERE  K.RCDAMD = I.INVAMT) "
			+ "),P as ( select CUSTOMER, "
			+ "sum( case when age_in_days <=15 then  balance else 0 end) below15days, "
			+ "sum(case when age_in_days between 16 and 29 then  balance else 0 end) days30, "
			+ "sum(case when age_in_days between 0 and 30 then  balance else 0 end) days0to30, "
			+ "sum(case when age_in_days between 31 and 44 then  balance else 0 end) days45, "
			+ "sum(case when age_in_days between 31 and 45 then  balance else 0 end) days30to45, "
			+ "sum(case when age_in_days between 46 and 60 then  balance else 0 end) days45to60, "
			+ "sum(case when age_in_days between 61 and 99 then  balance else 0 end) days60andabove, "
			+ "sum(case when age_in_days >= 90 then  balance else 0 end) days90andabove, "
			+ "sum(case when age_in_days >= 100 then  balance else 0 end) days100andabove, "
			+ "sum(case when age_in_days >= 120 then  balance else 0 end) days120andabove, "
			+ "sum(case when age_in_days between 46 and 89 then  balance else 0 end) days90, "
			+ "sum(case when age_in_days between 90 and 180 then  balance else 0 end) days180, "
			+ "sum(case when age_in_days > 180 then  balance else 0 end) above180days,  sum(balance) as balanceAmount,company from T1 "
			+ "group by CUSTOMER,company ) select CUSTOMER as customerCode, PM.PAYER_NAME customerName, COALESCE(PM.credit_days,0) as creditDays,COALESCE(credit_amnt,0.0) as creditLimit,COALESCE(sales_person,'') as accountManager,"
			+ "round(below15days :: numeric,2) as below15days, round(days30 :: numeric,2) as days30,round(days45 :: numeric,2) as days45, round(days90 :: numeric,2) as days90, round(days180 :: numeric,2) as days180,"
			+ "round(above180days :: numeric,2) as above180days, round(days0to30 :: numeric,2) as days0to30, round(days30to45 :: numeric,2) as days30to45,round(days45to60 :: numeric,2) as days45to60,"
			+ "round(days60andabove :: numeric,2) as days60andabove,round(days90andabove :: numeric,2) as days90andabove, "
			+ "round(balanceAmount :: numeric,2) as balanceAmount,round(days100andabove :: numeric,2) as days100andabove,round(days120andabove :: numeric,2) as days120andabove,CM.COUNTRY_NAME as location,company  from P , PAYER_MASTER PM "
			+ "LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID =PM.PAYER_COUNTRY_ID where P.CUSTOMER = PM.ACCT_HEAD_CODE " + "AND COMPANY = ?";
	
	public final static String GET_RECEIVABLE_AGEWISE_HDR_SOA = "With I as ( select * from ( "
			+ "select MLO CUSTOMER, INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,GI_COMPANY_CODE as COMPANY from GENERALINVOICE_HDR  union all "
			+ "select AGENT, INVOICE_NO, INVOICE_DT, TOTAL,SI_COMPANY_CODE from SINGLEINVOICE_HDR  union all "
			+ "select PAYER, INVOICE_NO, INVOICE_DT, TOTAL,'' as COMPANY from PHC_INVOICE_HDR  union all "
			+ "select CREDITNOTE_ACCOUNT_HEAD, CREDITNOTE_NO, CREDITNOTE_DATE, -BC_AMOUNT,COMPANY_CODE as COMPANY from CREDITNOTE_HDR union all "
			+ "select DEBITNOTE_ACCOUNT_HEAD, DEBITNOTE_NO, DEBITNOTE_DATE, BC_AMOUNT,COMPANY_CODE as COMPANY from DEBITNOTE_HDR union all "
			+ "select NEW_PAYER_CODE,TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,COMPANY_CODE as COMPANY from TRANSACTIONS_IN_OLD "
		
			
			+ " union all "
			/*+ "select CBD.SUB_ACCOUNT_CODE,CBD.Voucher_NO,CBH.VOUCHER_DT,-CBD.BC_AMOUNT,COMPANY from "
			+ "CASHBANK_RECEIPT_DTL CBD LEFT JOIN CASHBANK_RECEIPT_HDR "
			+ " CBH ON CBH.Voucher_NO =CBD.Voucher_NO where CBD.SUB_ACCOUNT_CODE is not null and CBD.ACCT_HEAD='20020002'"*/
			+ " SELECT CBD.SUB_ACCOUNT_CODE,CBD.Voucher_NO,CBH.VOUCHER_DT,- CBD.BC_AMOUNT,COMPANY"
			+ " FROM CASHBANK_RECEIPT_DTL CBD"
	        + " LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.Voucher_NO = CBD.Voucher_NO"
	        + " WHERE CBD.SUB_ACCOUNT_CODE IS NOT NULL AND CBD.ACCT_HEAD = '20020002'  " 
	            + " AND CBH.actual_voucher_no IS NULL"
	            + " AND CBH.voucher_no NOT IN (SELECT actual_voucher_no FROM cashbank_receipt_hdr"
	                                  + " WHERE actual_voucher_no IN ( SELECT Voucher_NO  FROM cashbank_receipt_hdr )"
	                                + "  )"
			
			+ " UNION all select PAYER,INVOICE_NO, INVOICE_DT, TOTAL,PHC_COMPANY_CODE from PHC_INVOICE_HDR ) temp "
			+ "WHERE INVOICE_DT <= TO_DATE(?,'DD-MM-YYYY') AND INVOICE_NO NOT IN (select INVOICE_NO from TEMP_INVOICE_SOA)), "
			+ "R AS (SELECT INVOICE, SUM(RCD_AMT_USD) RCDAMD "
			+ "FROM ( select INVOICE, VOUCHER_DT, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN CASHBANK_RECEIPT_HDR H   ON H.VOUCHER_NO  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO not like 'CON%'  and RECEIPT_VOUCHER_NO not like 'SET%' AND RECEIPT_VOUCHER_NO not between 'SIBR1600001'  AND 'SIBR1600557' "
			+ "union all select INVOICE, contra_dt, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN contra_entry H   ON H.contra_no  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO like 'CON%' union all "
			+ "select INVOICE, setoff_dt, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN setoff H   ON H.setoff_no  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO like 'SET%'  ) T "
			+ "where VOUCHER_DT <=  TO_DATE(?,'DD-MM-YYYY')GROUP BY INVOICE ),"
			+ " K as (select INVOICE, Sum(RCD_AMT_USD) RCDAMD,sum(RCD_AMT_LOCAL) RCDLOC from CB_RECEIPT_INVOICE_DTL CBI "
			+ " left join CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBI.RECEIPT_VOUCHER_NO "
			+ " where RECEIPT_VOUCHER_NO between 'SIBR1600001'  AND 'SIBR1600700' "
			+ " group by INVOICE),"
			+ " T1 as (  select CUSTOMER, INVAMT - COALESCE(RCDAMD,0) Balance, (TO_DATE(?,'DD-MM-YYYY') - INVOICE_DT::date)  age_in_days,COMPANY as company , INVOICE_DT "
			+ " from I left outer join R on I.INVOICE_NO = R.INVOICE    where INVAMT != COALESCE(RCDAMD,0)"
			+ " AND I.INVOICE_NO NOT IN (SELECT INVOICE_NO FROM I LEFT JOIN K ON K.INVOICE=I.INVOICE_NO WHERE  K.RCDAMD = I.INVAMT) "
			+ " ),P as ( select CUSTOMER, "
			+ "sum( case when age_in_days <=15 then  balance else 0 end) below15days, "
			+ "sum(case when age_in_days between 16 and 29 then  balance else 0 end) days30, "
			+ "sum(case when age_in_days between 0 and 30 then  balance else 0 end) days0to30, "
			+ "sum(case when age_in_days between 31 and 44 then  balance else 0 end) days45, "
			+ "sum(case when age_in_days between 31 and 44 then  balance else 0 end) days30to45, "
			+ "sum(case when age_in_days between 45 and 59 then  balance else 0 end) days45to60, "
			+ "sum(case when age_in_days >= 60 then  balance else 0 end) days60andabove, "
			+ "sum(case when age_in_days >= 90 then  balance else 0 end) days90andabove, "
			+ "sum(case when age_in_days >= 100 then  balance else 0 end) days100andabove, "
			+ "sum(case when age_in_days >= 120 then  balance else 0 end) days120andabove, "
			+ "sum(case when age_in_days between 46 and 89 then  balance else 0 end) days90, "
			+ "sum(case when age_in_days between 90 and 180 then  balance else 0 end) days180, "
			+ "sum(case when age_in_days > 180 then  balance else 0 end) above180days,  sum(balance) as balanceAmount,company , INVOICE_DT from T1 "
			+ "group by CUSTOMER,company ,INVOICE_DT ) select CUSTOMER as customerCode, PM.PAYER_NAME customerName, COALESCE(PM.credit_days,0) as creditDays,COALESCE(credit_amnt,0.0) as creditLimit,COALESCE(sales_person,'') as accountManager,"
			+ "round(below15days :: numeric,2) as below15days, round(days30 :: numeric,2) as days30,round(days45 :: numeric,2) as days45, round(days90 :: numeric,2) as days90, round(days180 :: numeric,2) as days180,"
			+ "round(above180days :: numeric,2) as above180days, round(days0to30 :: numeric,2) as days0to30, round(days30to45 :: numeric,2) as days30to45,round(days45to60 :: numeric,2) as days45to60,"
			+ "round(days60andabove :: numeric,2) as days60andabove,round(days90andabove :: numeric,2) as days90andabove, "
			+ "round(balanceAmount :: numeric,2) as balanceAmount,round(days100andabove :: numeric,2) as days100andabove,round(days120andabove :: numeric,2) as days120andabove,CM.COUNTRY_NAME as location,company ,INVOICE_DT  from P , PAYER_MASTER PM "
			+ "LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID =PM.PAYER_COUNTRY_ID where P.CUSTOMER = PM.ACCT_HEAD_CODE " + "AND COMPANY = ?";

	// ── NEW: breakup sourced from DB function vw_receivable_agewise_dtl ─────────
	// (copy of vw_soa_base_temp logic + ageing buckets — see db_scripts/vw_receivable_agewise_dtl.sql)
	// Function args: (customer, payer, fromdt, todt) -> we pass customer='', fromdt='',
	//   payer = customerCode (the MLO), todt = the report as-of date (fromDate).
	// Then filter the result set by company_code and drop near-zero balances.
	public final static String GET_RECEIVABLE_AGEWISE_DTL =
			"SELECT transactionno AS invoiceNO, transactiondate AS invoiceDate, "
			+ "transactionamount AS invoiceAmount, receivedamount AS receivedAmount, "
			+ "balanceamount AS balanceAmount, ageindays AS age_in_days, "
			+ "below15days, days30, days45, days90, days180, "
			+ "days0to30, days30to45, days45to60, days60andabove, "
			+ "days90andabove, days100andabove, days120andabove, above180days, "
			// AED columns returned by vw_receivable_agewise_dtl_aed (base * 3.6725)
			+ "balanceamountaed, below15daysaed, days30aed, days45aed, days90aed, days180aed, "
			+ "days0to30aed, days30to45aed, days45to60aed, days60andaboveaed, "
			+ "days90andaboveaed, days100andaboveaed, days120andaboveaed, above180daysaed, "
			+ "company_code AS company, location "
			+ "FROM vw_receivable_agewise_dtl_aed('', ?, '', ?) "
			+ "WHERE company_code = ? AND abs(balanceamount) > 1";

	// User Type scope (SoaAgentScope). ACTIVE_SOA_SCOPE reads the transaction-local setting ('' when none);
	// DTL_SCOPE_CONDITION is appended to GET_RECEIVABLE_AGEWISE_DTL only when a scope is active, so unscoped
	// users never touch fn_soa_created_docs.
	public final static String ACTIVE_SOA_SCOPE = "select coalesce(current_setting('marsa.soa_created_by', true), '')";
	public final static String DTL_SCOPE_CONDITION =
			" AND transactionno IN (SELECT d FROM fn_soa_created_docs(current_setting('marsa.soa_created_by', true)) d)";

	// ── OLD raw query — kept as fallback, superseded by the function-based version above ──
	public final static String GET_RECEIVABLE_AGEWISE_DTL_OLD = "With I as ( select * from(select INVOICE_NO, INVOICE_DT,"
			+ " BC_AMOUNT INVAMT,MLO,GI_COMPANY_CODE as COMPANY from GENERALINVOICE_HDR union "
			+ "select INVOICE_NO, INVOICE_DT, TOTAL,AGENT as MLO,SI_COMPANY_CODE from SINGLEINVOICE_HDR where invoice_no not in (select invoice_no from vw_indian_agent_jv) union "
			+ "select INVOICE_NO, INVOICE_DT, TOTAL,PAYER as MLO,'' as COMPANY from PHC_INVOICE_HDR union "
			+ "select DEBITNOTE_NO as INVOICE_NO, DEBITNOTE_DATE as INVOICE_DT, BC_AMOUNT, "
			+ "DEBITNOTE_ACCOUNT_HEAD as MLO,COMPANY_CODE as COMPANY from DEBITNOTE_HDR union "
			+ "select CREDITNOTE_NO as INVOICE_NO, CREDITNOTE_DATE as INVOICE_DT, -BC_AMOUNT, "
			+ "CREDITNOTE_ACCOUNT_HEAD as MLO,COMPANY_CODE as COMPANY from CREDITNOTE_HDR union all "
			
			+ " select TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,NEW_PAYER_CODE,COMPANY_CODE as COMPANY from TRANSACTIONS_IN_OLD "
	
			
			
			+ " union 	\r\n" +
			"		SELECT dtl.journal_no, MAX(hdr.journal_date) AS INVOICE_DT,\r\n" +
			"		       SUM(COALESCE(dtl.journal_debitusd,0) - COALESCE(dtl.journal_creditusd,0)) AS BC_AMOUNT,\r\n" +
			"		       dtl.sub_account_code, MAX(dtl.company) AS COMPANY\r\n" +
			"		FROM journalvoucher_dtl dtl\r\n" +
			"		LEFT JOIN journalvoucher_hdr hdr ON hdr.journal_no = dtl.journal_no\r\n" +
			"		WHERE dtl.journal_account_head IN ('10080001','20040001')\r\n" +
			"		AND hdr.journal_narration NOT ILIKE ANY(ARRAY['%System Generated JV for Advance Allocation%'])\r\n" +
			"		AND hdr.journal_no NOT IN (select journal_no from vw_indian_agent_jv)\r\n" +
			"		AND dtl.journal_narration NOT IN (select vw.journal_narration from vw_opening_bal vw left join cb_receipt_invoice_dtl crid on crid.invoice = vw.invoice_no where crid.invoice is not null)\r\n" +
			"		GROUP BY dtl.journal_no, dtl.sub_account_code, dtl.journal_narration\r\n" +
			"		HAVING SUM(COALESCE(dtl.journal_debitusd,0) - COALESCE(dtl.journal_creditusd,0)) <> 0 union"
			
			/*+ "select CBD.Voucher_NO,CBH.VOUCHER_DT,-CBD.BC_AMOUNT,CBD.SUB_ACCOUNT_CODE,COMPANY from"
			+ " CASHBANK_RECEIPT_DTL CBD LEFT JOIN CASHBANK_RECEIPT_HDR "
			+ " CBH ON CBH.Voucher_NO =CBD.Voucher_NO where CBD.SUB_ACCOUNT_CODE is not null "
			+ "and CBD.ACCT_HEAD='20020002' "
			
			*/
			
			+ " SELECT CBD.Voucher_NO,CBH.VOUCHER_DT,- CBD.BC_AMOUNT,CBD.SUB_ACCOUNT_CODE,COMPANY"
			+ " FROM CASHBANK_RECEIPT_DTL CBD"
	        + " LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.Voucher_NO = CBD.Voucher_NO"
	        + " WHERE CBD.SUB_ACCOUNT_CODE IS NOT NULL AND CBD.ACCT_HEAD IN ('20020002','20040001')  "
	            + " AND CBH.actual_voucher_no IS NULL"
	            + " AND CBH.voucher_no NOT IN (SELECT actual_voucher_no FROM cashbank_receipt_hdr"
	                                  + " WHERE actual_voucher_no IN ( SELECT Voucher_NO  FROM cashbank_receipt_hdr )"
	                                + "  )"
			
			+ " UNION select INVOICE_NO, INVOICE_DT, TOTAL,PAYER as MLO,PHC_COMPANY_CODE from PHC_INVOICE_HDR ) temp "
			+ "where MLO = ? and INVOICE_DT<= TO_DATE(?,'DD-MM-YYYY') AND INVOICE_NO NOT IN (select INVOICE_NO from TEMP_INVOICE_SOA)),"
			+ "R AS (SELECT INVOICE, SUM(RCD_AMT_USD) RCDAMD "
			+ "FROM ( select INVOICE, VOUCHER_DT, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN CASHBANK_RECEIPT_HDR H   ON H.VOUCHER_NO  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO not like 'CON%'  and RECEIPT_VOUCHER_NO not like 'SET%' and RECEIPT_VOUCHER_NO not between 'SIBR1600001'  AND 'SIBR1600557' "
			+ "union all select INVOICE, contra_dt, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN contra_entry H   ON H.contra_no  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO like 'CON%' union all "
			+ "select INVOICE, setoff_dt, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN setoff H   ON H.setoff_no  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO like 'SET%'  ) T "
			+ "where VOUCHER_DT <=  TO_DATE(?,'DD-MM-YYYY')GROUP BY INVOICE ),"
			+ " K as (select INVOICE, Sum(RCD_AMT_USD) RCDAMD,sum(RCD_AMT_LOCAL) RCDLOC from CB_RECEIPT_INVOICE_DTL CBI "
			+ " left join CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBI.RECEIPT_VOUCHER_NO "
			+ " where RECEIPT_VOUCHER_NO between 'SIBR1600001'  AND 'SIBR1600700' "
			+ " group by INVOICE),"
			+ "Pending as "
			+ "(select INVOICE_NO, INVOICE_DT, INVAMT, COALESCE(RCDAMD,0) RCDAMD , "
			+ "INVAMT - COALESCE(RCDAMD,0) Balance, (TO_DATE(?,'DD-MM-YYYY') - INVOICE_DT::date)  age_in_days,COMPANY  from I "
			+ "left outer join R on I.INVOICE_NO = R.INVOICE   where INVAMT != COALESCE(RCDAMD,0)"
			+ " AND I.INVOICE_NO NOT IN (SELECT INVOICE_NO FROM I LEFT JOIN K ON K.INVOICE=I.INVOICE_NO WHERE  K.RCDAMD = I.INVAMT) )"
			+ "select INVOICE_NO as invoiceNO, TO_CHAR(INVOICE_DT,'DD-MM-YYYY') as invoiceDate, INVAMT invoiceAmount, RCDAMD receivedAmount, "
			+ "Balance balanceAmount, age_in_days, " + "case when age_in_days <=15 then  balance else 0 end below15days, "
			+ "case when age_in_days between 16 and 30 then  balance else 0 end days30, "
			+ "case when age_in_days between 31 and 45 then  balance else 0 end days45, "
			+ "case when age_in_days between 46 and 89 then  balance else 0 end days90, "
			+ "case when age_in_days between 90 and 180 then  balance else 0 end days180, "
			+ "case when age_in_days between 0 and 30 then  balance else 0 end days0to30, "
			+ "case when age_in_days between 31 and 45 then  balance else 0 end days30to45, "
			+ "case when age_in_days between 46 and 60 then  balance else 0 end days45to60, "
			+ "case when age_in_days between 61 and 90 then  balance else 0 end days60andabove, "
			+ "case when age_in_days between 91 and 100 then  balance else 0 end days90andabove, "
			+ "case when age_in_days between 101 and 120 then  balance else 0 end days100andabove, "
			+ "case when age_in_days between 121 and 180 then  balance else 0 end days120andabove, "
			+ "case when age_in_days > 180 then  balance else 0 end above180days,COMPANY,CM.LOCATION as location from Pending "
			+ "LEFT JOIN COMPANY_MASTER CM ON CM.COMPANY_CODE = COMPANY WHERE COMPANY =?";
/*
	public static final String CHECK_PAYER_COMPANY = "select count(*) from receivable_forecasting where payer_id=? and company_code=?";*/
/*	public static final String CHECK_PAYER_COMPANY = "select count(*) from receivable_forecasting"
			+ " where payer_id=? and company_code= ? and to_char(created_dt, 'YYYY-MM') = to_char(now(), 'YYYY-MM') " ;*/
	public static final String CHECK_PAYER_COMPANY = "select count(*) from receivable_forecasting "
			+ " where payer_id=?  and to_char(created_dt, 'YYYY-MM') = to_char(now(), 'YYYY-MM') and company_code = ?  " ;


	public static final String INSERT_RECEIVABLE_FORE_CASTING = "INSERT INTO receivable_forecasting "
			+ "(payer_id,company_code,forecast_amt ,created_by ,created_dt , modified_by , modified_dt) values(?,?,?,?,to_timestamp(?,'yyyy-MM-dd HH:mm:ss.SSS'),?,?)";

	public static final String UPDATE_RECEIVABLE_FORE_CASTING = "update receivable_forecasting"
					+ " set forecast_amt=? , modified_by = ? , modified_dt = to_timestamp(?,'yyyy-MM-dd HH:mm:ss.SSS')  where payer_id=? and company_code=?";
	
	
	public static final String GET_PAYER = "  select payment_center_country from payer_master WHERE PAYER_CODE = ?";
	public static final String GET_RECEIVABLE_AGEWISE_FOR_ENTRY = "With I as ( select * from ( "
			+ "select MLO CUSTOMER, INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,GI_COMPANY_CODE as COMPANY from GENERALINVOICE_HDR  union "
			+ "select AGENT, INVOICE_NO, INVOICE_DT, TOTAL,SI_COMPANY_CODE from SINGLEINVOICE_HDR  union "
			+ "select PAYER, INVOICE_NO, INVOICE_DT, TOTAL,'' as COMPANY from PHC_INVOICE_HDR  union "
			+ "select CREDITNOTE_ACCOUNT_HEAD, CREDITNOTE_NO, CREDITNOTE_DATE, -BC_AMOUNT,COMPANY_CODE as COMPANY from CREDITNOTE_HDR union all "
			+ "select DEBITNOTE_ACCOUNT_HEAD, DEBITNOTE_NO, DEBITNOTE_DATE, BC_AMOUNT,COMPANY_CODE as COMPANY from DEBITNOTE_HDR union all "
			+ "select NEW_PAYER_CODE,TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,COMPANY_CODE as COMPANY from TRANSACTIONS_IN_OLD "

			+ " union "
			+ " SELECT CBD.SUB_ACCOUNT_CODE,CBD.Voucher_NO,CBH.VOUCHER_DT,- CBD.BC_AMOUNT,COMPANY"
			+ " FROM CASHBANK_RECEIPT_DTL CBD"
	        + " LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.Voucher_NO = CBD.Voucher_NO"
	        + " WHERE CBD.SUB_ACCOUNT_CODE IS NOT NULL AND CBD.ACCT_HEAD = '20020002'  " 
	            + " AND CBH.actual_voucher_no IS NULL"
	            + " AND CBH.voucher_no NOT IN (SELECT actual_voucher_no FROM cashbank_receipt_hdr"
	                                  + " WHERE actual_voucher_no IN ( SELECT Voucher_NO  FROM cashbank_receipt_hdr )"
	                                + "  )"
		/*	+ "select CBD.SUB_ACCOUNT_CODE,CBD.Voucher_NO,CBH.VOUCHER_DT,-CBD.BC_AMOUNT,COMPANY from CASHBANK_RECEIPT_DTL CBD LEFT JOIN CASHBANK_RECEIPT_HDR "
			+ " CBH ON CBH.Voucher_NO =CBD.Voucher_NO where CBD.SUB_ACCOUNT_CODE is not null "
			+ "and CBD.ACCT_HEAD='20020002' "*/
			
			+ " UNION select PAYER,INVOICE_NO, INVOICE_DT, TOTAL,PHC_COMPANY_CODE from PHC_INVOICE_HDR ) temp "
			+ "WHERE INVOICE_DT <= TO_DATE(?,'DD-MM-YYYY') AND INVOICE_NO NOT IN (select INVOICE_NO from TEMP_INVOICE_SOA)), "
			+ "R AS (SELECT INVOICE, SUM(RCD_AMT_USD) RCDAMD "
			+ "FROM ( select INVOICE, VOUCHER_DT, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN CASHBANK_RECEIPT_HDR H   ON H.VOUCHER_NO  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO not like 'CON%'  and RECEIPT_VOUCHER_NO not like 'SET%' AND RECEIPT_VOUCHER_NO not between 'SIBR1600001'  AND 'SIBR1600557' "
			+ "union all select INVOICE, contra_dt, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN contra_entry H   ON H.contra_no  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO like 'CON%' union all "
			+ "select INVOICE, setoff_dt, RCD_AMT_USD from CB_RECEIPT_INVOICE_DTL D "
			+ "LEFT OUTER JOIN setoff H   ON H.setoff_no  = D.RECEIPT_VOUCHER_NO "
			+ "where RECEIPT_VOUCHER_NO like 'SET%'  ) T "
			+ "where VOUCHER_DT <=  TO_DATE(?,'DD-MM-YYYY')GROUP BY INVOICE ), "
			+ " K as (select INVOICE, Sum(RCD_AMT_USD) RCDAMD,sum(RCD_AMT_LOCAL) RCDLOC from CB_RECEIPT_INVOICE_DTL CBI "
			+ " left join CASHBANK_RECEIPT_HDR CBH ON CBH.VOUCHER_NO = CBI.RECEIPT_VOUCHER_NO "
			+ " where RECEIPT_VOUCHER_NO between 'SIBR1600001'  AND 'SIBR1600700' "
			+ " group by INVOICE), "
			+ "T1 as (  select CUSTOMER, INVAMT - COALESCE(RCDAMD,0) Balance, (TO_DATE(?,'DD-MM-YYYY') - INVOICE_DT::date)  age_in_days,COMPANY as company "
			+ "from I left outer join R on I.INVOICE_NO = R.INVOICE    where INVAMT != COALESCE(RCDAMD,0) "
			+ " AND I.INVOICE_NO NOT IN (SELECT INVOICE_NO FROM I LEFT JOIN K ON K.INVOICE=I.INVOICE_NO WHERE  K.RCDAMD = I.INVAMT) "
			+ "),P as ( select CUSTOMER, "
			+ "sum( case when age_in_days <=15 then  balance else 0 end) below15days, "
			+ "sum(case when age_in_days between 16 and 29 then  balance else 0 end) days30, "
			+ "sum(case when age_in_days between 0 and 30 then  balance else 0 end) days0to30, "
			+ "sum(case when age_in_days between 31 and 44 then  balance else 0 end) days45, "
			+ "sum(case when age_in_days between 31 and 44 then  balance else 0 end) days30to45, "
			+ "sum(case when age_in_days between 45 and 60 then  balance else 0 end) days45to60, "
			+ "sum(case when age_in_days >= 60 then  balance else 0 end) days60andabove, "
			+ "sum(case when age_in_days between 60 and 99 then  balance else 0 end) days60to99new, "
			+ "sum(case when age_in_days >= 90 then  balance else 0 end) days90andabove, "
			+ "sum(case when age_in_days >= 100 then  balance else 0 end) days100andabove, "
			+ "sum(case when age_in_days >= 120 then  balance else 0 end) days120andabove, "
			+ "sum(case when age_in_days between 46 and 89 then  balance else 0 end) days90, "
			+ "sum(case when age_in_days between 90 and 180 then  balance else 0 end) days180, "
			+ "sum(case when age_in_days > 180 then  balance else 0 end) above180days,  sum(balance) as balanceAmount,company from T1 "
			+ "group by CUSTOMER,company ), "
			+ "monthCollection as (select sub_account_code subAccountCode,sum(bc_amount) as collectionAmount from ( "
			+ "select cbd.sub_account_code,cbd.bc_amount,cbh.voucher_dt from cashbank_receipt_dtl cbd "
			+ "left join cashbank_receipt_hdr cbh on cbh.voucher_no=cbd.voucher_no "
			+ "where cbd.sub_account_code is not null and cbd.sub_account_code !='' "
			+ "and voucher_dt between (select (date_trunc('month', TO_DATE(?,'DD-MM-YYYY'))) :: date as fromDate) and "
			+ "(select (date_trunc('month', TO_DATE(?,'DD-MM-YYYY') ):: date+'1month'::interval-'1day'::interval)::date as toDate) "
			+ " and cbd.company=?) temp group by sub_account_code) "
			+ "select CUSTOMER as customerCode, PM.PAYER_NAME customerName, COALESCE(PM.credit_days,0) as creditDays,COALESCE(credit_amnt,0.0) as creditLimit,COALESCE(sales_person,'') as accountManager, "
			+ "round(below15days :: numeric,2) as below15days, round(days30 :: numeric,2) as days30,round(days45 :: numeric,2) as days45, round(days90 :: numeric,2) as days90, round(days180 :: numeric,2) as days180, "
			+ "round(above180days :: numeric,2) as above180days, round(days0to30 :: numeric,2) as days0to30, round(days30to45 :: numeric,2) as days30to45,round(days45to60 :: numeric,2) as days45to60, "
			+ "round(days60andabove :: numeric,2) as days60andabove,round(days90andabove :: numeric,2) as days90andabove, round(days60to99new :: numeric,2) as days60to99new,"
			+ "round(balanceAmount :: numeric,2) as balanceAmount,round(days100andabove :: numeric,2) as days100andabove, "
			+ "round(days120andabove :: numeric,2) as days120andabove,CM.COUNTRY_NAME as location, "
			+ "company,coalesce(collectionAmount,0) collectionAmount,coalesce(rf.forecast_amt,0) foreCastingAmt  from P , PAYER_MASTER PM "
			+ "LEFT JOIN COUNTRY_MASTER CM ON CM.COUNTRY_ID =PM.PAYER_COUNTRY_ID "
			+ "LEFT JOIN monthCollection on monthCollection.subAccountCode =PM.ACCT_HEAD_CODE "
			+ " LEFT JOIN  (select * from receivable_forecasting where"
			+ " to_char(to_date(?, 'DD/MM/YYYY'), 'YYYY-MM') = to_char(created_dt, 'YYYY-MM') and company_code = ? ) rf "
			+ "ON    rf.payer_id=pm.acct_head_code "
			+ "WHERE p.customer = pm.acct_head_code "
			+" AND   company =  ? ";

	public static final String GET_AGENT_VENDOR_COUNTRY ="select v.vendor_country_id from vendor_agent_mapping vm , " +
			" vendor_master v where vm.vendor_code = v.vendor_code 	and vm.emp_id = ? " ; 	
	
	//public static final String CONSOLIDATED_AGEWISE = "select * from vw_soa_test_consolidated(?, ?, ?, ? )";
	public static final String CONSOLIDATED_AGEWISE_NEW = "select * from vw_soa_consolidated_ind(?, ?,?, ?, ?, ?)";

	//public static final String CONSOLIDATED_AGEWISE = "select (select distinct mlo_category from mlo_master  where acct_head_code=customercodenew) as customerCategory,* from vw_soa_consolidated(?, ?,?, ?, ?, ?)";
	
	public static final String CONSOLIDATED_AGEWISE = " select distinct customerCode,customerName,sum(balanceAmount) balanceAmount,sum (days0to30) days0to30, "
			+ "	sum(days30to45)days30to45,sum(days45to60) days45to60,sum(days60andabove) days60andabove,sum(days100andabove)days100andabove,location, "
			+ "	sum(collectedamount)collectedamount,sum(not_past_due) not_past_due,sum(days31to60) days31to60,sum(days61to90) days61to90,sum(days91to120) days91to120,sum(days121to150) days121to150,sum(days151to180) days151to180,sum(days181to270) days181to270,sum(days271to365) days271to365,sum(days365above) days365above,sum(adays0to30) adays0to30 from (select (select distinct mlo_category from mlo_master  where acct_head_code=customercodenew) "
			+ "	as customerCategory,* from vw_soa_consolidated(?, ?,?, ?, ?, ?,?, ?, ?)  ) x "
			+ " group by customerCode,customerName,location order by customerCode,customerName ";

	public static final String CONSOLIDATED_AGEWISE_FDR = "select * from vw_soa_consolidated_with_fdr(?, ?,?, ?, ?, ?)";
	
	public static final String CONSOLIDATED_PC_AGEWISE = "select * from vw_soa_con_pcw_age(?, ?, ?, ? )";
	
//	public static final String CONSOLIDATED_AGEWISE_ADRIAN = "select * from vw_soa_consolidated_adrian(?, ?,?, ?, ?, ?)";
	
	public static final String CONSOLIDATED_AGEWISE_ADRIAN = "select * from vw_soa_bank_consolidated(?)";
	
	public static final String CONSOLIDATED_AGEWISE_ADRIAN_TARDE = " select * from vw_soa_bank_consolidated_trade(?,?,?,?)";


	public static final String CONSOLIDATED_AGEWISE1 = "select * from vw_soa_consolidated(?, ?,?, ?, ?, ?) order by balanceamount desc limit ?";
	
	public static final String CONSOLIDATED_AGEWISE_Customer= " select customercode customerCode,customername customerName,balanceamount balanceAmount,netamount,grossamount,friamount,days0to30,days30to45,days45to60,days60andabove,days90andabove,days100andabove from vw_soa_consolidated_customer(?, ?,?, ?, ?, ?)  where not null_or_empty(customercode) ";

	public static final String CONSOLIDATED_PayerGroup_AGEWISE_Customer=   
			"    select payergroupcode,payergroupname, balanceamount balanceAmount,netamount,grossamount,friamount,days0to30,days30to45,days45to60,days60andabove,days90andabove,days100andabove from  vw_soa_consolidated_payer_group(?, ?,?, ?, ?, ?) order by payergroupcode asc ";

	public static final String CONSOLIDATED_PayerGroup_AGEWISE_Customer1=   
			"    select sno , company ,payergroupcode,payergroupname, balanceamount balanceAmount,netamount,grossamount,friamount,days0to30,days30to45,days45to60,days60andabove,days90andabove,days100andabove,  countryname,coalesce(collectedamount,0) collectedamount from  vw_get_soa_payer_group(?, ?,?, ?,?, ?, ?,?)  ";

	//public static final String getWeekData = " select to_char(w_start_date,'dd/mm/yyyy') w_start_date ,to_char(current_date,'dd/mm/yyyy') w_end_date from week_date_start_monday where week in (select get_week_no_current_date::int-1  from get_week_no_current_date()) ";
	
	public static final String getWeekData = " select to_char(w_start_date::date,'dd/mm/yyyy') as w_start_date,to_char(w_end_date::date,'dd/mm/yyyy') as w_end_date from week_date_start_monday  where (now()-interval '7 day')::date  between w_start_date::date and w_end_date::date ";
}
