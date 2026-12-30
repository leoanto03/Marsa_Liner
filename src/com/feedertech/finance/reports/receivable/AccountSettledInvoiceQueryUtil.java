package com.feedertech.finance.reports.receivable;

public class AccountSettledInvoiceQueryUtil {
	public static final String GET_COMPANY_LIST = "select company_code as id, company_name as company ,Short_name as text from company_master order by location";

	public static final String GET_MLO_LIST = "select acct_head_code as id, acct_head_code ||  ' - ' || payer_name as text from payer_master order by payer_name";

	public static final String INVOICE_LIST = " select INVOICE as jvNumber,INVOICE as id,Invoice as text from CB_RECEIPT_INVOICE_DTL";

	public static final String GET_INVOICE_LIST_FOR_PAYER = " select INVOICE as id,Invoice as text from CB_RECEIPT_INVOICE_DTL where ACCT_HEAD = ? group by INVOICE ";

	public static final String GET_REPORT_DATA = "WITH VESSELINFO as (select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a, singleinvoice_bl_dtl b, "
			+ "			vessel_master c where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no "
			+ "			UNION select invoice_no,vessel as vessel_name,VOYAGE_CODE as voyage  from GENERALINVOICE_HDR "
			+ "			UNION select transaction_no, '' as vessel,Voyage from transactions_in_old "
			+ "			Union select invoice_no, vessel AS vessel_name, VOYAGE AS voyage  from phc_invoice_bl_dtl ), "
			+ "			X as (select INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,TC_AMOUNT as tcAmount,MLO,VESSEL,VOYAGE_CODE,POL,POD,GI_COMPANY_CODE COMPANY, "
			+ "			'' as sailingDate,SECTOR as service from GENERALINVOICE_HDR union "
			+ "			select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SBL.VESSEL as VESSEL,SBL.VOYAGE as VOYAGE , "
			+ "			BLH.POL as POL,BLH.POD as POD,SI_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service "
			+ "			from SINGLEINVOICE_HDR SIH LEFT JOIN SINGLEINVOICE_BL_DTL SBL ON SBL.INVOICE_NO =SIH.INVOICE_NO "
			+ "			LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =SBL.BL_NO LEFT JOIN VOYAGE ON SBL.VOYAGE = VOYAGE_ID "
			+ "			LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND SBL.VOYAGE=LS.VOYAGE_ID "
			+ "			AND BLH.LOADING_NO =LS.LOADING_ID ) union select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SIH.VESSEL as VESSEL,SIH.VOYAGE as VOYAGE , "
			+ "			SIH.POL as POL,SIH.POD as POD,SI_COMPANY_CODE,TO_CHAR(SIH.sailing_date,'DD-MM-YYYY') as sailingDate,'' as service "
			+ "			from safeen_invoice_hdr SIH union select SSIH.INVOICE_NO, SSIH.INVOICE_DT, SSIH.TOTAL,SSIH.AMTTOTAL,SSIH.AGENT as MLO,SSIH.VESSEL as VESSEL,SSIH.VOYAGE as VOYAGE ,"
			+ "			SSIH.POL as POL,SSIH.POD as POD,SI_COMPANY_CODE,TO_CHAR(SSIH.sailing_date,'DD-MM-YYYY') as sailingDate,'' as service"
			+ "			from safeen_sin_invoice_hdr SSIH "
			+ "         union "
			+ "	        select ssgh.INVOICE_NO, ssgh.INVOICE_DT, ssgh.bc_amount,ssgh.tc_amount,ssgh.mlo as MLO,ssgh.VESSEL as VESSEL,ssgh.voyage_code  as VOYAGE ,"
			+ "	        ssgh.POL as POL,ssgh.POD as POD,GI_COMPANY_CODE,'' as sailingDate,ssgh.sector  as service "
			+ "	        from safeen_sin_generalinvoice_hdr ssgh "
			+ "         union select INVOICE_NO, INVOICE_DT, TOTAL,AMTTOTAL,PAYER as MLO ,'' as VESSEL,'' as VOYAGE ,'' as POL,'' as POD,'' as COMPANY, "
			+ "			'' as sailingDate,'' as service from PHC_INVOICE_HDR union "
			+ "			select CREDITNOTE_NO as INVOICE_NO, CREDITNOTE_DATE as INVOICE_DT, - BC_AMOUNT,-TC_AMOUNT,CREDITNOTE_ACCOUNT_HEAD as MLO, "
			+ "			vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD,COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from CREDITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=CREDITNOTE_INVOICE_NO union "
			+ "			select DEBITNOTE_NO as INVOICE_NO, DEBITNOTE_DATE as INVOICE_DT,  BC_AMOUNT,TC_AMOUNT,DEBITNOTE_ACCOUNT_HEAD as MLO, "
			+ "			vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD,COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from DEBITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=DEBITNOTE_INVOICE_NO union "
			+ "			select TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,TC_AMOUNT,NEW_PAYER_CODE,'' as VESSEL,VOYAGE ,POL, POD , "
			+ "			COMPANY_CODE as COMPANY,TO_CHAR(SAILING_DATE,'DD-MM-YYYY') as sailingDate,SECTOR as service  from TRANSACTIONS_IN_OLD UNION "
			+ "			select CBD.Voucher_NO,CBH.VOUCHER_DT,-CBD.BC_AMOUNT,-CBD.TC_AMOUNT,CBD.SUB_ACCOUNT_CODE,'' as VESSEL,'' as VOYAGE,'' as POL, "
			+ "			'' as POD,COMPANY,'' as sailingdate,sector_id from CASHBANK_RECEIPT_DTL CBD LEFT JOIN CASHBANK_RECEIPT_HDR "
			+ "			CBH ON CBH.Voucher_NO =CBD.Voucher_NO where CBD.SUB_ACCOUNT_CODE is not null and CBD.ACCT_HEAD='20020002' "
			+ "			UNION select PH.INVOICE_NO, PH.INVOICE_DT, PH.TOTAL,PH.AMTTOTAL,PH.PAYER as MLO,PHCBL.VESSEL as VESSEL,PHCBL.VOYAGE as VOYAGE , "
			+ "			BLH.POL as POL,BLH.POD as POD,PHC_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service "
			+ "			from PHC_INVOICE_HDR PH LEFT JOIN PHC_INVOICE_BL_DTL PHCBL ON PHCBL.INVOICE_NO =PH.INVOICE_NO "
			+ "			LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =PHCBL.BL_NO LEFT JOIN VOYAGE ON PHCBL.VOYAGE = VOYAGE_ID "
			+ "			LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND PHCBL.VOYAGE=LS.VOYAGE_ID "
			+ "			AND BLH.LOADING_NO =LS.LOADING_ID ) "
			+ "			UNION SELECT INVOICE_NO,INVOICE_DT,0.0 as BC_TOTAL,0.0 as TC_TOTAL,'' as MLO,'' as VESSEL,'' as VOYAGE , "
			+ "			'' as POL,'' as POD,COMPANY_CODE,'' as sailingDate,'' as service  FROM OLD_SIN_INV_ALLOCATED_IN_NEW) "
			+ "			select ACCT_HEAD ||  ' - ' || PM.PAYER_NAME as mloCode,PM.PAYER_NAME as mloName,CB_RECEIPT_INVOICE_DTL.INVOICE as docNo ,COALESCE(TO_CHAR(X.INVOICE_DT,'DD-MM-YYYY'),'NA') as docDate, "
			+ "			RECEIPT_VOUCHER_NO as recNo,TO_CHAR(CBR.VOUCHER_DT,'DD-MM-YYYY') recDt,COALESCE(CBR.CHEQUE_NO,'NA') as chqNo,case when CBR.CHEQUE_DT <> '0001-01-01 00:00:00.000' and null_or_empty(CBR.CHEQUE_DT::varchar) = true then null else COALESCE(TO_CHAR(CBR.CHEQUE_DT,'DD-MM-YYYY'),'NA') end as chqDt, "
			+ "			CB_RECEIPT_INVOICE_DTL.RCD_AMT_USD as usdAmt,CB_RECEIPT_INVOICE_DTL.RCD_AMT_LOCAL as localAmt ,X.POL,X.POD,X.SERVICE,X.VOYAGE_CODE as VOYAGE,X.sailingDate,EM.EMP_NAME as postedName "
			+ "			from CB_RECEIPT_INVOICE_DTL LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD "
			+ "			LEFT JOIN CASHBANK_RECEIPT_HDR CBR ON CBR.VOUCHER_NO =CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO  LEFT JOIN EMPLOYEE_MASTER EM ON CBR.CREATED_BY = EM.EMP_ID "
			+ "			LEFT JOIN X ON X.INVOICE_NO = CB_RECEIPT_INVOICE_DTL.INVOICE ";

	public static final String PUR_INVOICE_LIST = "select INVOICE as id,Invoice as text from Cb_Payment_Invoice_Dtl group by INVOICE ";

	public static final String GET_VENDOR_LIST = "select acct_head_code as id, acct_head_code ||  ' - ' || vendor_name as text from vendor_master order by vendor_name asc ";

	public static final String GET_INVOICE_LIST_FOR_VENDOR = "select INVOICE as id,Invoice as text from Cb_Payment_Invoice_Dtl where ACCT_HEAD = ? group by INVOICE ";

	public static final String GET_ACCT_PAYABLE_SETTLED_REPORT_DATA_OLD = "WITH X as (SELECT INVOICE_NO,INVOICE_DT,COMPANY_CODE FROM PURCHASE_INVOICE_HDR "
			+ "UNION SELECT PUR_CREDITNOTE_NO,PUR_CREDITNOTE_DATE,PUR_COMPANY_CODE from PURCHASE_CREDITNOTE_HDR ) "
			+ "select ACCT_HEAD ||  ' - ' || ven.VENDOR_NAME as vendorCode,ven.VENDOR_NAME as vendorName,Cb_Payment_Invoice_Dtl.INVOICE as docNo, "
			+ "TO_CHAR(X.INVOICE_DT,'DD-MM-YYYY') as docDate, " + "PAYMENT_VOUCHER_NO as recNo,TO_CHAR(CBP.VOUCHER_DT,'DD-MM-YYYY') recDt,COALESCE(CBP.CHEQUE_NO,'NA') as chqNo, "
			+ "COALESCE(TO_CHAR(CBP.CHEQUE_DT,'DD-MM-YYYY'),'NA') as chqDt, " + "Cb_Payment_Invoice_Dtl.RCD_AMT_USD as usdAmt,Cb_Payment_Invoice_Dtl.RCD_AMT_LOCAL as localAmt "
			+ "from Cb_Payment_Invoice_Dtl LEFT JOIN VENDOR_MASTER ven ON ven.ACCT_HEAD_CODE = ACCT_HEAD "
			+ "LEFT JOIN Cashbank_Pay_Hdr CBP ON CBP.VOUCHER_NO=Cb_Payment_Invoice_Dtl.PAYMENT_VOUCHER_NO " + "LEFT JOIN X ON X.INVOICE_NO = Cb_Payment_Invoice_Dtl.INVOICE ";

	public static final String GET_ACCT_PAYABLE_SETTLED_REPORT_DATA = "WITH X as (SELECT INVOICE_NO,INVOICE_DT,COMPANY_CODE FROM PURCHASE_INVOICE_HDR "
			+ "UNION SELECT PUR_CREDITNOTE_NO,PUR_CREDITNOTE_DATE,PUR_COMPANY_CODE from PURCHASE_CREDITNOTE_HDR ) "
			+ "select ACCT_HEAD ||  ' - ' || ven.VENDOR_NAME as vendorCode,ven.VENDOR_NAME as vendorName,Cb_Payment_Invoice_Dtl.INVOICE as docNo, "
			+ "TO_CHAR(X.INVOICE_DT,'DD-MM-YYYY') as docDate, " + "PAYMENT_VOUCHER_NO as recNo,TO_CHAR(CBP.VOUCHER_DT,'DD-MM-YYYY') recDt,COALESCE(CBP.CHEQUE_NO,'NA') as chqNo, "
			+ "COALESCE(TO_CHAR(CBP.CHEQUE_DT,'DD-MM-YYYY'),'NA') as chqDt, "
			+ "COALESCE(Cb_Payment_Invoice_Dtl.RCD_AMT_USD,0.0) as usdAmt,COALESCE(Cb_Payment_Invoice_Dtl.RCD_AMT_LOCAL,0.0) as localAmt, "
			+ "COALESCE(LPO.LPO_NO,'NA') as lpoNo,COALESCE(LPO.AMOUNT_USD,0.0) as lpoBCAmount,COALESCE(LPO.AMOUNT_LOCAL,0.0) as lpoTCAmount, "
			+ "COALESCE(PIH.BC_AMOUNT,0.0) as pinBCAmount,COALESCE(PIH.TC_AMOUNT,0.0) as pinTCAmount "
			+ "from Cb_Payment_Invoice_Dtl LEFT JOIN VENDOR_MASTER ven ON ven.ACCT_HEAD_CODE = ACCT_HEAD "
			+ "LEFT JOIN Cashbank_Pay_Hdr CBP ON CBP.VOUCHER_NO=Cb_Payment_Invoice_Dtl.PAYMENT_VOUCHER_NO " + "LEFT JOIN X ON X.INVOICE_NO = Cb_Payment_Invoice_Dtl.INVOICE "
			+ "LEFT JOIN PURCHASE_INVOICE_HDR PIH ON PIH.INVOICE_No = Cb_Payment_Invoice_Dtl.INVOICE " + "LEFT JOIN LPO_HDR LPO ON LPO.LPO_NO =PIH.PURCHASE_NO";

	public static String GET_AGENT_USER = "select emp_id as id,emp_name as text from employee_master  where status ='Y' and emp_id=?";

	public static String GET_USER = "select emp_id as id,emp_name as text from employee_master  where status ='Y'";

	public static String GET_COMPANY_NAME = " select company_name from company_master where company_code =? ";

	public static final String GET_REPORT_DATA_AGENCYRECEIPT_MLO = "select CBD.sub_account_code ||  ' - ' || PM.PAYER_NAME as mloCode,PM.PAYER_NAME as mloName,"
			// +
			// "CB_RECEIPT_INVOICE_DTL.INVOICE as docNo ,COALESCE(TO_CHAR(X.INVOICE_DT,'DD-MM-YYYY'),'NA') as docDate, "
			+ " CBR.VOUCHER_NO as recNo,TO_CHAR(CBR.VOUCHER_DT,'DD-MM-YYYY') recDt,COALESCE(CBR.CHEQUE_NO,'NA') as chqNo,COALESCE(TO_CHAR(CBR.CHEQUE_DT,'DD-MM-YYYY'),'NA') as chqDt, "
			+ "CBD.bc_amount as usdAmt,CBD.tc_amount as localAmt,EM.EMP_NAME as postedName,CBD.company as companyCode " + " from CASHBANK_RECEIPT_dtl CBD "

			+ " LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = sub_account_code " + "LEFT JOIN CASHBANK_RECEIPT_HDR CBR ON CBR.VOUCHER_NO =CBD.voucher_no "
			+ "LEFT JOIN EMPLOYEE_MASTER EM ON CBR.CREATED_BY = EM.EMP_ID ";

	public static final String GET_REPORT_DATA_AGENCYRECEIPT_AGENTWISE = "select CBR.sub_account_code ||  ' - ' || VM.VENDOR_NAME as mloCode,VM.VENDOR_NAME as mloName,"
			// +
			// "CB_RECEIPT_INVOICE_DTL.INVOICE as docNo ,COALESCE(TO_CHAR(X.INVOICE_DT,'DD-MM-YYYY'),'NA') as docDate, "
			+ " CBR.VOUCHER_NO as recNo,TO_CHAR(CBR.VOUCHER_DT,'DD-MM-YYYY') recDt,COALESCE(CBR.CHEQUE_NO,'NA') as chqNo,COALESCE(TO_CHAR(CBR.CHEQUE_DT,'DD-MM-YYYY'),'NA') as chqDt, "
			+ "CBR.bc_amount as usdAmt,CBR.tc_amount as localAmt,EM.EMP_NAME as postedName,CBR.company_code as companyCode " + " from CASHBANK_RECEIPT_HDR CBR "

			+ " LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE = sub_account_code " + "LEFT JOIN EMPLOYEE_MASTER EM ON CBR.CREATED_BY = EM.EMP_ID ";

	public static final String GET_REPORT_DATA_AGENCYRECEIPT_AGENTONLY = "select CBR.sub_account_code ||  ' - ' || VM.VENDOR_NAME as mloCode,VM.VENDOR_NAME as mloName,"
			// +
			// "CB_RECEIPT_INVOICE_DTL.INVOICE as docNo ,COALESCE(TO_CHAR(X.INVOICE_DT,'DD-MM-YYYY'),'NA') as docDate, "
			+ " CBR.VOUCHER_NO as recNo,TO_CHAR(CBR.VOUCHER_DT,'DD-MM-YYYY') recDt,COALESCE(CBR.CHEQUE_NO,'NA') as chqNo,COALESCE(TO_CHAR(CBR.CHEQUE_DT,'DD-MM-YYYY'),'NA') as chqDt, "
			+ "CBR.bc_amount as usdAmt,CBR.tc_amount as localAmt,EM.EMP_NAME as postedName,CBR.company_code as companyCode " + " from CASHBANK_RECEIPT_HDR CBR "

			+ " LEFT JOIN VENDOR_MASTER VM ON VM.ACCT_HEAD_CODE = sub_account_code " + "LEFT JOIN EMPLOYEE_MASTER EM ON CBR.CREATED_BY = EM.EMP_ID ";

	public static final String GET_REPORT_DATA_AGENCYRECEIPT =
	// "select CBD.ACCT_HEAD ||  ' - ' || PM.PAYER_NAME as mloCode,PM.PAYER_NAME as mloName,"
	// +
	// "CB_RECEIPT_INVOICE_DTL.INVOICE as docNo ,COALESCE(TO_CHAR(X.INVOICE_DT,'DD-MM-YYYY'),'NA') as docDate, "
	"  select CBR.VOUCHER_NO as recNo,TO_CHAR(CBR.VOUCHER_DT,'DD-MM-YYYY') recDt,COALESCE(CBR.CHEQUE_NO,'NA') as chqNo,COALESCE(TO_CHAR(CBR.CHEQUE_DT,'DD-MM-YYYY'),'NA') as chqDt, "
			+ "CBR.bc_amount as usdAmt,CBR.tc_amount as localAmt,EM.EMP_NAME as postedName,CBR.company_code as companyCode " + " from CASHBANK_RECEIPT_HDR CBR "

			// + " LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD "
			+ "LEFT JOIN CASHBANK_RECEIPT_DTL CBD ON CBD.VOUCHER_NO =CBR.voucher_no " + "LEFT JOIN EMPLOYEE_MASTER EM ON CBR.CREATED_BY = EM.EMP_ID ";

	public static final String GET_REPORT_DATA1 = " WITH VESSELINFO as (select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a, singleinvoice_bl_dtl b, "
			+ "vessel_master c where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no "
			+ "UNION select invoice_no,vessel as vessel_name,VOYAGE_CODE as voyage  from GENERALINVOICE_HDR "
			+ "UNION select transaction_no, '' as vessel,Voyage from transactions_in_old "
			+ "Union select invoice_no, vessel AS vessel_name, VOYAGE AS voyage  from phc_invoice_bl_dtl ), "
			+ "X as (select INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,TC_AMOUNT as tcAmount,MLO,VESSEL,VOYAGE_CODE,POL,POD,GI_COMPANY_CODE COMPANY, "
			+ "'' as sailingDate,SECTOR as service from GENERALINVOICE_HDR union "
			+ "select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SBL.VESSEL as VESSEL,SBL.VOYAGE as VOYAGE , "
			+ "BLH.POL as POL,BLH.POD as POD,SI_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service "
			+ "from SINGLEINVOICE_HDR SIH LEFT JOIN SINGLEINVOICE_BL_DTL SBL ON SBL.INVOICE_NO =SIH.INVOICE_NO "
			+ "LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =SBL.BL_NO LEFT JOIN VOYAGE ON SBL.VOYAGE = VOYAGE_ID "
			+ "LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND SBL.VOYAGE=LS.VOYAGE_ID "
			+ "AND BLH.LOADING_NO =LS.LOADING_ID ) union select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SIH.VESSEL as VESSEL,SIH.VOYAGE as VOYAGE ,SIH.POL as POL,SIH.POD as POD,SI_COMPANY_CODE,TO_CHAR(SIH.sailing_date,'DD-MM-YYYY') as sailingDate,'' as service from safeen_invoice_hdr SIH "
			+ " union select SSIH.INVOICE_NO, SSIH.INVOICE_DT, SSIH.TOTAL,SSIH.AMTTOTAL,SSIH.AGENT as MLO,SSIH.VESSEL as VESSEL,SSIH.VOYAGE as VOYAGE ,"
			+ "	SSIH.POL as POL,SSIH.POD as POD,SI_COMPANY_CODE,TO_CHAR(SSIH.sailing_date,'DD-MM-YYYY') as sailingDate,'' as service "
			+ "	from safeen_sin_invoice_hdr SSIH "
			+ " union select ssgh.INVOICE_NO, ssgh.INVOICE_DT, ssgh.bc_amount,ssgh.tc_amount,ssgh.mlo as MLO,ssgh.VESSEL as VESSEL,ssgh.voyage_code  as VOYAGE ,"
			+ "	ssgh.POL as POL,ssgh.POD as POD,GI_COMPANY_CODE,'' as sailingDate,ssgh.sector  as service "
			+ "	from safeen_sin_generalinvoice_hdr ssgh "
			+ " union "
			+ " select INVOICE_NO, INVOICE_DT, TOTAL,AMTTOTAL,PAYER as MLO ,'' as VESSEL,'' as VOYAGE ,'' as POL,'' as POD,'' as COMPANY, "
			+ "'' as sailingDate,'' as service from PHC_INVOICE_HDR union "
			+ "select CREDITNOTE_NO as INVOICE_NO, CREDITNOTE_DATE as INVOICE_DT, - BC_AMOUNT,-TC_AMOUNT,CREDITNOTE_ACCOUNT_HEAD as MLO, "
			+ "vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD,COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from CREDITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=CREDITNOTE_INVOICE_NO union "
			+ "select DEBITNOTE_NO as INVOICE_NO, DEBITNOTE_DATE as INVOICE_DT,  BC_AMOUNT,TC_AMOUNT,DEBITNOTE_ACCOUNT_HEAD as MLO, "
			+ "vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD,COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from DEBITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=DEBITNOTE_INVOICE_NO union "
			+ "select TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,TC_AMOUNT,NEW_PAYER_CODE,'' as VESSEL,VOYAGE ,POL, POD , "
			+ "COMPANY_CODE as COMPANY,TO_CHAR(SAILING_DATE,'DD-MM-YYYY') as sailingDate,SECTOR as service  from TRANSACTIONS_IN_OLD UNION "
			+ "select CBD.Voucher_NO,CBH.VOUCHER_DT,-CBD.BC_AMOUNT,-CBD.TC_AMOUNT,CBD.SUB_ACCOUNT_CODE,'' as VESSEL,'' as VOYAGE,'' as POL, '' as POD,COMPANY,'' as sailingdate,sector_id from CASHBANK_RECEIPT_DTL CBD LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.Voucher_NO = CBD.Voucher_NO where CBD.SUB_ACCOUNT_CODE is not null and CBD.ACCT_HEAD='20020002'"
			+ "UNION select PH.INVOICE_NO, PH.INVOICE_DT, PH.TOTAL,PH.AMTTOTAL,PH.PAYER as MLO,PHCBL.VESSEL as VESSEL,PHCBL.VOYAGE as VOYAGE , "
			+ "BLH.POL as POL,BLH.POD as POD,PHC_COMPANY_CODE,TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service "
			+ "from PHC_INVOICE_HDR PH LEFT JOIN PHC_INVOICE_BL_DTL PHCBL ON PHCBL.INVOICE_NO =PH.INVOICE_NO "
			+ "LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =PHCBL.BL_NO LEFT JOIN VOYAGE ON PHCBL.VOYAGE = VOYAGE_ID "
			+ "LEFT JOIN LOADING_SUMMARY LS ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND PHCBL.VOYAGE=LS.VOYAGE_ID "
			+ "AND BLH.LOADING_NO =LS.LOADING_ID ) "
			+ "UNION SELECT INVOICE_NO,INVOICE_DT,0.0 as BC_TOTAL,0.0 as TC_TOTAL,'' as MLO,'' as VESSEL,'' as VOYAGE , "
			+ "'' as POL,'' as POD,COMPANY_CODE,'' as sailingDate,'' as service  FROM OLD_SIN_INV_ALLOCATED_IN_NEW) "
			+ "select ACCT_HEAD as payerCode, ACCT_HEAD ||  ' - ' || PM.PAYER_NAME as mloCode,PM.PAYER_NAME as mloName,"
			+ "sum(CB_RECEIPT_INVOICE_DTL.RCD_AMT_USD) as usdAmt from CB_RECEIPT_INVOICE_DTL LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD "
			+ "LEFT JOIN CASHBANK_RECEIPT_HDR CBR ON CBR.VOUCHER_NO =CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO " + "LEFT JOIN EMPLOYEE_MASTER EM ON CBR.CREATED_BY = EM.EMP_ID "
			+ "LEFT JOIN X ON X.INVOICE_NO = CB_RECEIPT_INVOICE_DTL.INVOICE";
			
}
